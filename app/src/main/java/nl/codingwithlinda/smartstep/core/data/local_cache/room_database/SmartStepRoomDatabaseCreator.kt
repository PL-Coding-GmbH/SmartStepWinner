package nl.codingwithlinda.smartstep.core.data.local_cache.room_database

import android.content.Context
import androidx.room.Room

object SmartStepRoomDatabaseCreator {
    @Volatile
    private var dbInstance : SmartStepDatabase? = null

    @Synchronized
    fun getInstance(context: Context): SmartStepDatabase{

        return dbInstance ?: synchronized(this){
            val db = Room.databaseBuilder<SmartStepDatabase>(
                context,
                SmartStepDatabase::class.java,
                SmartStepDatabase.databaseName
            /* FEEDBACK: Minor - fallbackToDestructiveMigration(false) will wipe the entire
             * database when a migration path is missing. For a step counting app where users
             * accumulate their daily step history over weeks, this could silently delete all their
             * data after an app update that changes the DB schema. You already have 6 schema
             * versions. Recommend writing explicit Migration objects for each version bump:
             *
             *   val MIGRATION_6_7 = object : Migration(6, 7) {
             *       override fun migrate(db: SupportSQLiteDatabase) {
             *           // ALTER TABLE ... ADD COLUMN ...
             *       }
             *   }
             *
             *   Room.databaseBuilder(...)
             *       .addMigrations(MIGRATION_6_7)
             *       .build() */
            ).fallbackToDestructiveMigration(false)
                .build()


            dbInstance = db
            dbInstance!!

        }
    }
}