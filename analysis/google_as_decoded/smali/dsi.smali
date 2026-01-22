.class final Ldsi;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ldsi;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ldsi;

    .line 2
    .line 3
    invoke-direct {v0}, Ldsi;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ldsi;->a:Ldsi;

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
    .locals 10

    .line 1
    check-cast p1, Lizc;

    .line 2
    .line 3
    const-string p0, "$this$dataTypeDescriptor"

    .line 4
    .line 5
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    const-string p0, "timestampInMillis"

    .line 9
    .line 10
    sget-object v0, Lizr;->c:Lizr;

    .line 11
    .line 12
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 13
    .line 14
    .line 15
    const-string p0, "conversationEntityId"

    .line 16
    .line 17
    sget-object v0, Lizx;->c:Lizx;

    .line 18
    .line 19
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 20
    .line 21
    .line 22
    new-instance p0, Lizm;

    .line 23
    .line 24
    const-string v6, "NOTIFICATION_SMART_ACTION"

    .line 25
    .line 26
    const-string v7, "REPORT_SAFE_CONFIRMATION"

    .line 27
    .line 28
    const-string v0, "ONBOARDING"

    .line 29
    .line 30
    const-string v1, "SUBTLE"

    .line 31
    .line 32
    const-string v2, "WARNING"

    .line 33
    .line 34
    const-string v3, "FULL_MESSAGE"

    .line 35
    .line 36
    const-string v4, "PERMISSIONS_NEEDED"

    .line 37
    .line 38
    const-string v5, "REPORT_CONFIRMATION"

    .line 39
    .line 40
    filled-new-array/range {v0 .. v7}, [Ljava/lang/String;

    .line 41
    .line 42
    .line 43
    move-result-object v0

    .line 44
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 45
    .line 46
    .line 47
    move-result-object v0

    .line 48
    const-string v1, "com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.UiScreen"

    .line 49
    .line 50
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 51
    .line 52
    .line 53
    const-string v0, "uiScreen"

    .line 54
    .line 55
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 56
    .line 57
    .line 58
    new-instance p0, Lizm;

    .line 59
    .line 60
    const-string v8, "BACK_BUTTON_CLICK"

    .line 61
    .line 62
    const-string v9, "REPORT_SAFE_BUTTON_CLICK"

    .line 63
    .line 64
    const-string v0, "IMPRESSION"

    .line 65
    .line 66
    const-string v1, "DISMISS_BUTTON_CLICK"

    .line 67
    .line 68
    const-string v2, "SETTINGS_BUTTON_CLICK"

    .line 69
    .line 70
    const-string v3, "EXPAND_CLICK"

    .line 71
    .line 72
    const-string v4, "LEARN_MORE_BUTTON_CLICK"

    .line 73
    .line 74
    const-string v5, "VIEW_FULL_MESSAGE_BUTTON_CLICK"

    .line 75
    .line 76
    const-string v6, "REPORT_BUTTON_CLICK"

    .line 77
    .line 78
    const-string v7, "DISMISS_UI_CLICK"

    .line 79
    .line 80
    filled-new-array/range {v0 .. v9}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v0

    .line 84
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    const-string v1, "com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.UiEvent"

    .line 89
    .line 90
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 91
    .line 92
    .line 93
    const-string v0, "uiEvent"

    .line 94
    .line 95
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 96
    .line 97
    .line 98
    sget-object p0, Locn;->a:Locn;

    .line 99
    .line 100
    return-object p0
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
