package lk.sandun.studentmanagerpro.validation;

public class Validator {
    public static final String EMAIL_VALIDATION = "^[a-zA-Z0-9_!#$%&'*+/=?`{|}~^.-]+@[a-zA-Z0-9.-]+$";
    public static final String MOBILE_VALIDATION = "^(0{1})(7{1})([0|1|2|4|5|6|7|8]{1})([0-9]{7})";
    public static final String STUDENT_ID_VALIDATION = "^STU-\\d{4}-\\d{3}$";
}