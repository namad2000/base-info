package ir.online.info.base.domain.exception;


import io.qoop.fault.handler.api.exception.ExceptionCode;

public interface CityExceptionCode extends ExceptionCode {

    String CITY_NOT_FOUND = "CITY_01";
    String CITY_DUPLICATE_IN_PROVINCE = "CITY_02";

}
