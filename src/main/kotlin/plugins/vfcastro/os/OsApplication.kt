package plugins.vfcastro.os

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class OsApplication

fun main(args: Array<String>) {
	runApplication<OsApplication>(*args)
}
