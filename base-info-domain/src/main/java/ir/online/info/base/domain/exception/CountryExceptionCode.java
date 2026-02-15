package ir.online.info.base.domain.exception;


import io.qoop.fault.handler.api.exception.ExceptionCode;

public interface CountryExceptionCode extends ExceptionCode {
    String COUNTRY_NOT_FOUND = "COUNTRY_01";
    String COUNTRY_DUPLICATED = "COUNTRY_02";
    String COUNTRY_ISO_CODE_DUPLICATED = "COUNTRY_03";
}
