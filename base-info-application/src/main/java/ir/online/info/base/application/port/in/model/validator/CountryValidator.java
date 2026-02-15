package ir.online.info.base.application.port.in.model.validator;


//@DomainValidator
//public record UserValidator(UserRepository userRepository) {
//
//    /**
//     * Check if mobile number is unique.
//     */
//    public void validateMobileUnique(String mobile) {
//        if (userRepository.existsByMobile(mobile)) {
//            throw DomainBusinessException.withParams(USER_DUPLICATE_MOBILE, mobile);
//        }
//    }
//
//    /**
//     * Check if private code is unique.
//     */
//    public void validatePrivateCodeUnique(String privateCode) {
//        if (userRepository.existsByPrivateCode(privateCode)) {
//            throw DomainBusinessException.withParams(USER_DUPLICATE_PRIVATE_CODE, privateCode);
//        }
//    }
//
//    /**
//     * Validate uniqueness for both mobile and private code.
//     */
//    public void validateUserUniqueness(String mobile, String privateCode) {
//        validateMobileUnique(mobile);
//        validatePrivateCodeUnique(privateCode);
//    }
//}
