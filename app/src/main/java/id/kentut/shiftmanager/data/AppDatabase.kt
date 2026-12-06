package id.kentut.shiftmanager.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        EmployeeEntity::class,
        ShiftTemplateEntity::class,
        ShiftAssignmentEntity::class,
        CompanyEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun employeeDao(): EmployeeDao
    abstract fun shiftTemplateDao(): ShiftTemplateDao
    abstract fun shiftAssignmentDao(): ShiftAssignmentDao
    abstract fun companyDao(): CompanyDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kentut_shift_manager.db"
                ).build().also { INSTANCE = it }
            }
    }
}
