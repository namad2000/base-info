package ir.online.info.base.domain.exception;


import io.qoop.fault.handler.api.exception.ExceptionCode;

public interface ProvinceExceptionCode extends ExceptionCode {

    String PROVINCE_NOT_FOUND = "PROVINCE_01";
    String PROVINCE_DUPLICATE_IN_COUNTRY = "PROVINCE_02";
}
