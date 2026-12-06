package id.kentut.shiftmanager.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface EmployeeDao {
    @Query("SELECT * FROM employees ORDER BY fullName COLLATE NOCASE")
    fun observeAll(): Flow<List<EmployeeEntity>>

    @Query("SELECT COUNT(*) FROM employees WHERE active = 1")
    fun observeActiveCount(): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(employee: EmployeeEntity): Long

    @Query("DELETE FROM employees WHERE id = :id")
    suspend fun deleteById(id: Long)
}

@Dao
interface ShiftTemplateDao {
    @Query("SELECT * FROM shift_templates ORDER BY name")
    fun observeAll(): Flow<List<ShiftTemplateEntity>>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(shift: ShiftTemplateEntity): Long
}

@Dao
interface ShiftAssignmentDao {
    @Query("SELECT * FROM shift_assignments WHERE workDate = :date ORDER BY id")
    fun observeForDate(date: String): Flow<List<ShiftAssignmentEntity>>

    @Query("SELECT COUNT(*) FROM shift_assignments WHERE workDate = :date")
    fun observeCountForDate(date: String): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insert(assignment: ShiftAssignmentEntity): Long
}

@Dao
interface CompanyDao {
    @Query("SELECT * FROM company_profile WHERE id = 1")
    fun observeProfile(): Flow<CompanyEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun save(company: CompanyEntity)
}
