package id.kentut.shiftmanager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "employees")
data class EmployeeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val employeeCode: String,
    val fullName: String,
    val department: String = "",
    val position: String = "",
    val active: Boolean = true
)

@Entity(tableName = "shift_templates")
data class ShiftTemplateEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val startTime: String,
    val endTime: String,
    val breakMinutes: Int = 0,
    val colorHex: String = "#3978F6",
    val crossesMidnight: Boolean = false
)

@Entity(tableName = "shift_assignments")
data class ShiftAssignmentEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val employeeId: Long,
    val shiftTemplateId: Long,
    val workDate: String,
    val status: String = "SCHEDULED",
    val note: String = ""
)

@Entity(tableName = "company_profile")
data class CompanyEntity(
    @PrimaryKey val id: Int = 1,
    val companyName: String = "Perusahaan Saya",
    val address: String = "",
    val phone: String = ""
)
