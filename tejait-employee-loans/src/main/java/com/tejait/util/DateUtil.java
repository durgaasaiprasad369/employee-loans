package com.tejait.util;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Date;

public class DateUtil {
	
	public static LocalDateTime convert (Date date) {
	    return date.toInstant()
	      .atZone(ZoneId.of("UTC"))
	      .toLocalDateTime();
	}
}
