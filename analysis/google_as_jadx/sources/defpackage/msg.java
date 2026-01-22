package defpackage;

import com.google.android.libraries.barhopper.Barcode;
/* compiled from: PG */
/* renamed from: msg  reason: default package */
/* loaded from: classes.dex */
public enum msg implements mob {
    OPERATION_UNKNOWN(0),
    OPERATION_CONTENT_SUGGESTIONS_CLASSIFY_CONTENT_CALL(1),
    OPERATION_CONTENT_SUGGESTIONS_SUGGEST_CONTENT_CALL(2),
    VISUAL_CORTEX_SERVICE_CREATED_CALL(3),
    VISUAL_CORTEX_SERVICE_DISCONNECTED_CALL(4),
    VISUAL_CORTEX_PIPELINE_UPDATE_CALL(5),
    AUTOFILL_SERVICE_CREATED_CALL(6),
    AUTOFILL_SERVICE_DISCONNECTED_CALL(7),
    CONTENT_SUGGESTIONS_PROCESS_CONTEXT_IMAGE_CALL(8),
    SCREENSHOT_INTELLIGENCE_RETRIEVE_SMART_ACTIONS(9),
    SCREENSHOT_INTELLIGENCE_REQUEST_SMART_ACTIONS(10),
    SCREENSHOT_INTELLIGENCE_WAIT_FOR_SMART_ACTIONS(11),
    SCREENSHOT_INTELLIGENCE_BARCODE_EXTRACT_PARSE_CONTENTS(12),
    SCREENSHOT_INTELLIGENCE_BOARDING_PASS_GATE_PARSE_CONTENTS(13),
    SCREENSHOT_INTELLIGENCE_BOARDING_PASS_CLASSIFY_SELECTIONS(14),
    SCREENSHOT_INTELLIGENCE_OCR_PARSE_CONTENTS(15),
    OCR_ENGINE_DETECTION_STAGE(16),
    OCR_ENGINE_DETECTION_STAGE_WITH_SCRIPT_DETECTION(18),
    OCR_ENGINE_RECOGNITION_STAGE(17),
    OCR_ENGINE_LATIN_AND_JAPANESE_RECOGNITION_STAGE(19),
    INTELLIGENCE_SERVICE_UPTIME(20),
    FEDEX_UNKNOWN_ERROR(21),
    FEDEX_FEATURE_DISABLED(22),
    FEDEX_PARSE_CRITERIA_FAILED(23),
    FEDEX_GET_PLAN_FAILED(24),
    FEDEX_RESOLVE_POLICY_FAILED(25),
    FEDEX_RESOLVE_POLICY_FAILED_POLICY_NOT_PRESENT_IN_THE_APK(26),
    FEDEX_RESOLVE_POLICY_FAILED_POLICY_INCOMPATIBLE_WITH_APK_POLICIES(27),
    FEDEX_CREATE_ITERATOR_FAILED(28),
    FEDEX_VERIFY_POLICY_COMPLIANCE_FAILED(29),
    FEDEX_VERIFY_POLICY_COMPLIANCE_FAILED_POLICY_VIOLATION(30),
    FEDEX_VERIFY_EGRESS_PARTICLES_WRONG_NUM_EGRESS_PARTICLES(31),
    FEDEX_VERIFY_EGRESS_PARTICLES_WRONG_EGRESS_PARTICLE(32),
    FEDEX_LOAD_DATA_GENERATE_EXAMPLES_MS(33),
    TEXT_CLASSIFIER_SUGGEST_SELECTION(34),
    TEXT_CLASSIFIER_SUGGEST_SELECTION_WITH_CLASSIFICATION(35),
    TEXT_CLASSIFIER_CLASSIFY_TEXT(36),
    TEXT_CLASSIFIER_SMART_SELECT_R(37),
    TEXT_CLASSIFIER_GENERATE_LINKS(38),
    TEXT_CLASSIFIER_SUGGEST_CONVERSATION_ACTIONS(39),
    TEXT_CLASSIFIER_DETECT_LANGUAGE(40),
    TEXT_CLASSIFIER_ANNOTATE_FRAGMENTS(41),
    PWM_API_PERSON_ID_TRANSLATOR(42),
    PWM_API_TOPN(43),
    PWM_API_LOOKUP(44),
    PWM_SCORING(45),
    PWM_FILTERING(46),
    PWM_AFFINITY_LABEL_ANNOTATOR(47),
    PWM_SIGNAL_MIXER(48);
    
    public final int X;

    msg(int i) {
        this.X = i;
    }

    public static msg b(int i) {
        switch (i) {
            case 0:
                return OPERATION_UNKNOWN;
            case 1:
                return OPERATION_CONTENT_SUGGESTIONS_CLASSIFY_CONTENT_CALL;
            case 2:
                return OPERATION_CONTENT_SUGGESTIONS_SUGGEST_CONTENT_CALL;
            case 3:
                return VISUAL_CORTEX_SERVICE_CREATED_CALL;
            case 4:
                return VISUAL_CORTEX_SERVICE_DISCONNECTED_CALL;
            case Barcode.PRODUCT /* 5 */:
                return VISUAL_CORTEX_PIPELINE_UPDATE_CALL;
            case Barcode.SMS /* 6 */:
                return AUTOFILL_SERVICE_CREATED_CALL;
            case Barcode.TEXT /* 7 */:
                return AUTOFILL_SERVICE_DISCONNECTED_CALL;
            case 8:
                return CONTENT_SUGGESTIONS_PROCESS_CONTEXT_IMAGE_CALL;
            case Barcode.WIFI /* 9 */:
                return SCREENSHOT_INTELLIGENCE_RETRIEVE_SMART_ACTIONS;
            case Barcode.GEO /* 10 */:
                return SCREENSHOT_INTELLIGENCE_REQUEST_SMART_ACTIONS;
            case Barcode.CALENDAR_EVENT /* 11 */:
                return SCREENSHOT_INTELLIGENCE_WAIT_FOR_SMART_ACTIONS;
            case Barcode.DRIVER_LICENSE /* 12 */:
                return SCREENSHOT_INTELLIGENCE_BARCODE_EXTRACT_PARSE_CONTENTS;
            case Barcode.BOARDING_PASS /* 13 */:
                return SCREENSHOT_INTELLIGENCE_BOARDING_PASS_GATE_PARSE_CONTENTS;
            case 14:
                return SCREENSHOT_INTELLIGENCE_BOARDING_PASS_CLASSIFY_SELECTIONS;
            case 15:
                return SCREENSHOT_INTELLIGENCE_OCR_PARSE_CONTENTS;
            case 16:
                return OCR_ENGINE_DETECTION_STAGE;
            case 17:
                return OCR_ENGINE_RECOGNITION_STAGE;
            case 18:
                return OCR_ENGINE_DETECTION_STAGE_WITH_SCRIPT_DETECTION;
            case 19:
                return OCR_ENGINE_LATIN_AND_JAPANESE_RECOGNITION_STAGE;
            case 20:
                return INTELLIGENCE_SERVICE_UPTIME;
            case 21:
                return FEDEX_UNKNOWN_ERROR;
            case 22:
                return FEDEX_FEATURE_DISABLED;
            case 23:
                return FEDEX_PARSE_CRITERIA_FAILED;
            case 24:
                return FEDEX_GET_PLAN_FAILED;
            case 25:
                return FEDEX_RESOLVE_POLICY_FAILED;
            case 26:
                return FEDEX_RESOLVE_POLICY_FAILED_POLICY_NOT_PRESENT_IN_THE_APK;
            case 27:
                return FEDEX_RESOLVE_POLICY_FAILED_POLICY_INCOMPATIBLE_WITH_APK_POLICIES;
            case 28:
                return FEDEX_CREATE_ITERATOR_FAILED;
            case 29:
                return FEDEX_VERIFY_POLICY_COMPLIANCE_FAILED;
            case 30:
                return FEDEX_VERIFY_POLICY_COMPLIANCE_FAILED_POLICY_VIOLATION;
            case 31:
                return FEDEX_VERIFY_EGRESS_PARTICLES_WRONG_NUM_EGRESS_PARTICLES;
            case 32:
                return FEDEX_VERIFY_EGRESS_PARTICLES_WRONG_EGRESS_PARTICLE;
            case 33:
                return FEDEX_LOAD_DATA_GENERATE_EXAMPLES_MS;
            case 34:
                return TEXT_CLASSIFIER_SUGGEST_SELECTION;
            case 35:
                return TEXT_CLASSIFIER_SUGGEST_SELECTION_WITH_CLASSIFICATION;
            case 36:
                return TEXT_CLASSIFIER_CLASSIFY_TEXT;
            case 37:
                return TEXT_CLASSIFIER_SMART_SELECT_R;
            case 38:
                return TEXT_CLASSIFIER_GENERATE_LINKS;
            case 39:
                return TEXT_CLASSIFIER_SUGGEST_CONVERSATION_ACTIONS;
            case 40:
                return TEXT_CLASSIFIER_DETECT_LANGUAGE;
            case 41:
                return TEXT_CLASSIFIER_ANNOTATE_FRAGMENTS;
            case 42:
                return PWM_API_PERSON_ID_TRANSLATOR;
            case 43:
                return PWM_API_TOPN;
            case 44:
                return PWM_API_LOOKUP;
            case 45:
                return PWM_SCORING;
            case 46:
                return PWM_FILTERING;
            case 47:
                return PWM_AFFINITY_LABEL_ANNOTATOR;
            case 48:
                return PWM_SIGNAL_MIXER;
            default:
                return null;
        }
    }

    @Override // defpackage.mob
    public final int a() {
        return this.X;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return Integer.toString(this.X);
    }
}
