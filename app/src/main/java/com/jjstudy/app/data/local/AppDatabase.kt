package com.jjstudy.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [QuizRecordEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun quizRecordDao(): QuizRecordDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * v1 -> v2 안전한 마이그레이션: 기존 기록을 보존하면서 score 컬럼 추가 및 기존 기록 점수 자동 계산
         */
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE quiz_records ADD COLUMN score INTEGER NOT NULL DEFAULT 0")
                db.execSQL(
                    """
                    UPDATE quiz_records
                    SET score = CAST(
                        ROUND(
                            (1000.0 * (5.0 / (4.0 + ((CASE WHEN elapsedTimeMs > 100 THEN elapsedTimeMs ELSE 100 END) / 1000.0 / (CASE WHEN totalQuestions > 0 THEN totalQuestions ELSE 1 END)))))
                            * (1.0 + (CASE WHEN totalQuestions > 10 THEN (totalQuestions - 10) * 0.01 ELSE 0.0 END))
                            * (CAST(correctCount AS REAL) / (CASE WHEN totalQuestions > 0 THEN totalQuestions ELSE 1 END))
                        ) AS INTEGER
                    )
                    WHERE totalQuestions > 0 AND correctCount > 0
                    """
                )
            }
        }

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "jjstudy_db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
