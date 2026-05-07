package org.werun.studentsecuritysystem

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class StudentSecuritySystemApplication

fun main(args: Array<String>) {
    runApplication<StudentSecuritySystemApplication>(*args)
}
