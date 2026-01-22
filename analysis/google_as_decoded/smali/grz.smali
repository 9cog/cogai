.class final Lgrz;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lgrz;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lgrz;

    .line 2
    .line 3
    invoke-direct {v0}, Lgrz;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lgrz;->a:Lgrz;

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
    .locals 27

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
    sget-object v1, Lizr;->c:Lizr;

    .line 11
    .line 12
    const-string v2, "version"

    .line 13
    .line 14
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 15
    .line 16
    .line 17
    new-instance v1, Lizm;

    .line 18
    .line 19
    const-string v25, "SHOW_OFFER_CHIP"

    .line 20
    .line 21
    const-string v26, "COPY_TRANSLATE_FIRST_TIME_USE_CONFIRMED"

    .line 22
    .line 23
    const-string v3, "UNKNOWN"

    .line 24
    .line 25
    const-string v4, "AUTO_DISMISSED"

    .line 26
    .line 27
    const-string v5, "USER_DISMISSED"

    .line 28
    .line 29
    const-string v6, "FIRST_TIME_USE_DIALOG"

    .line 30
    .line 31
    const-string v7, "SKIP_OFFER_CHIP"

    .line 32
    .line 33
    const-string v8, "DOWNLOAD_COPY_TRANSLATE_LANGUAGE"

    .line 34
    .line 35
    const-string v9, "DOWNLOAD_FULL_TRANSLATE_LANGUAGE"

    .line 36
    .line 37
    const-string v10, "DOWNLOAD_COPY_TRANSLATE_LANGUAGE_COMPLETED"

    .line 38
    .line 39
    const-string v11, "DOWNLOAD_FULL_TRANSLATE_LANGUAGE_COMPLETED"

    .line 40
    .line 41
    const-string v12, "DOWNLOAD_FAILED"

    .line 42
    .line 43
    const-string v13, "CHANGE_FULL_TRANSLATE_LANGUAGE_IN_LANGUAGE_PICKER"

    .line 44
    .line 45
    const-string v14, "CHANGE_COPY_TRANSLATE_LANGUAGE_IN_LANGUAGE_PICKER"

    .line 46
    .line 47
    const-string v15, "FULL_TRANSLATE_LANGUAGE_NO_CHANGED"

    .line 48
    .line 49
    const-string v16, "CHANGE_FULL_TRANSLATE_TARGET_LANGUAGE"

    .line 50
    .line 51
    const-string v17, "CHANGE_FULL_TRANSLATE_SOURCE_LANGUAGE"

    .line 52
    .line 53
    const-string v18, "COPY_TRANSLATE_LANGUAGE_NO_CHANGED"

    .line 54
    .line 55
    const-string v19, "CHANGE_COPY_TRANSLATE_TARGET_LANGUAGE"

    .line 56
    .line 57
    const-string v20, "CHANGE_COPY_TRANSLATE_SOURCE_LANGUAGE"

    .line 58
    .line 59
    const-string v21, "CANCEL_DOWNLOAD_REQUIRED"

    .line 60
    .line 61
    const-string v22, "SHOW_FULL_PAGE_TRANSLATE_CHIP"

    .line 62
    .line 63
    const-string v23, "SHOW_COPIED_TEXT_TRANSLATE_CHIP"

    .line 64
    .line 65
    const-string v24, "FULL_TRANSLATE_FIRST_TIME_USE_CONFIRMED"

    .line 66
    .line 67
    filled-new-array/range {v3 .. v26}, [Ljava/lang/String;

    .line 68
    .line 69
    .line 70
    move-result-object v3

    .line 71
    invoke-static {v3}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 72
    .line 73
    .line 74
    move-result-object v3

    .line 75
    const-string v4, "com.google.android.apps.miphone.aiai.translate.pecan.TranslateUserStateLabel.ChipsState"

    .line 76
    .line 77
    invoke-direct {v1, v4, v3}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 78
    .line 79
    .line 80
    const-string v3, "chipsState"

    .line 81
    .line 82
    invoke-virtual {v0, v3, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 83
    .line 84
    .line 85
    new-instance v1, Lizt;

    .line 86
    .line 87
    sget-object v3, Lizx;->c:Lizx;

    .line 88
    .line 89
    invoke-direct {v1, v3}, Lizt;-><init>(Lhie;)V

    .line 90
    .line 91
    .line 92
    const-string v3, "selectedSourceLanguage"

    .line 93
    .line 94
    invoke-virtual {v0, v3, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 95
    .line 96
    .line 97
    sget-object v1, Lizr;->c:Lizr;

    .line 98
    .line 99
    invoke-virtual {v0, v2, v1}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 100
    .line 101
    .line 102
    sget-object v0, Locn;->a:Locn;

    .line 103
    .line 104
    return-object v0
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
