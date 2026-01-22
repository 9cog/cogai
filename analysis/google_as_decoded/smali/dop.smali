.class final Ldop;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ldop;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ldop;

    .line 2
    .line 3
    invoke-direct {v0}, Ldop;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ldop;->a:Ldop;

    .line 7
    .line 8
    return-void
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Logp;-><init>(I)V

    .line 3
    .line 4
    .line 5
    return-void
    .line 6
    .line 7
    .line 8
    .line 9
    .line 10
    .line 11
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final bridge synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 20

    .line 1
    move-object/from16 v0, p1

    .line 2
    .line 3
    check-cast v0, Lizc;

    .line 4
    .line 5
    const-string v1, "$this$dataTypeDescriptor"

    .line 6
    .line 7
    invoke-static {v0, v1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    const-string v1, "timestampMillis"

    .line 11
    .line 12
    sget-object v2, Lizr;->c:Lizr;

    .line 13
    .line 14
    invoke-virtual {v0, v1, v2}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lizm;

    .line 18
    .line 19
    const-string v18, "COUGH_REPORTED"

    .line 20
    .line 21
    const-string v19, "SNORE_REPORTED"

    .line 22
    .line 23
    const-string v2, "SERVICE_DISABLED"

    .line 24
    .line 25
    const-string v3, "QUERY_STATUS_SUCCESS"

    .line 26
    .line 27
    const-string v4, "START_DETECTION_STATUS_SUCCESS"

    .line 28
    .line 29
    const-string v5, "START_DETECTION_CHRE_UNAVAILABLE"

    .line 30
    .line 31
    const-string v6, "STATUS_CHRE_UNAVAILABLE"

    .line 32
    .line 33
    const-string v7, "STATUS_UNSUPPORTED_EVENT"

    .line 34
    .line 35
    const-string v8, "STATUS_ACCESS_DENIED"

    .line 36
    .line 37
    const-string v9, "AIAI_INTERNAL_ERROR"

    .line 38
    .line 39
    const-string v10, "DETECTION_RESULT_AVAILABLE"

    .line 40
    .line 41
    const-string v11, "STOP_DETECTION"

    .line 42
    .line 43
    const-string v12, "ONBOARDING_DISPLAYED"

    .line 44
    .line 45
    const-string v13, "ONBOARDING_ALLOWED"

    .line 46
    .line 47
    const-string v14, "ONBOARDING_DISALLOWED"

    .line 48
    .line 49
    const-string v15, "CONSENT_DISPLAYED"

    .line 50
    .line 51
    const-string v16, "CONSENT_GRANTED"

    .line 52
    .line 53
    const-string v17, "CONSENT_REVOKED"

    .line 54
    .line 55
    filled-new-array/range {v2 .. v19}, [Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    invoke-static {v2}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 60
    .line 61
    .line 62
    move-result-object v2

    .line 63
    const-string v3, "com.google.android.apps.miphone.aiai.chronicle.data.hub.ambientcontext.federation.statusevent.AmbientContextServiceStatus"

    .line 64
    .line 65
    invoke-direct {v1, v3, v2}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 66
    .line 67
    .line 68
    const-string v2, "serviceStatus"

    .line 69
    .line 70
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 71
    .line 72
    .line 73
    const-string v1, "packageName"

    .line 74
    .line 75
    sget-object v2, Lizx;->c:Lizx;

    .line 76
    .line 77
    invoke-virtual {v0, v1, v2}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 78
    .line 79
    .line 80
    new-instance v1, Lizq;

    .line 81
    .line 82
    sget-object v2, Lizp;->c:Lizp;

    .line 83
    .line 84
    invoke-direct {v1, v2}, Lizq;-><init>(Lhie;)V

    .line 85
    .line 86
    .line 87
    const-string v2, "eventTypes"

    .line 88
    .line 89
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 90
    .line 91
    .line 92
    sget-object v0, Locn;->a:Locn;

    .line 93
    .line 94
    return-object v0
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
.end method
