.class final Ldsb;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ldsb;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ldsb;

    .line 2
    .line 3
    invoke-direct {v0}, Ldsb;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Ldsb;->a:Ldsb;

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
    .locals 4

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
    const-string p0, "id"

    .line 9
    .line 10
    sget-object v0, Lizx;->c:Lizx;

    .line 11
    .line 12
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 13
    .line 14
    .line 15
    const-string p0, "timestampMillis"

    .line 16
    .line 17
    sget-object v0, Lizr;->c:Lizr;

    .line 18
    .line 19
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 20
    .line 21
    .line 22
    const-string p0, "packageName"

    .line 23
    .line 24
    sget-object v0, Lizx;->c:Lizx;

    .line 25
    .line 26
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 27
    .line 28
    .line 29
    new-instance p0, Lizm;

    .line 30
    .line 31
    const-string v0, "PHISHING"

    .line 32
    .line 33
    const-string v1, "PASSWORD_THEFT"

    .line 34
    .line 35
    const-string v2, "OTHER"

    .line 36
    .line 37
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    const-string v1, "com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.RiskType"

    .line 46
    .line 47
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 48
    .line 49
    .line 50
    const-string v0, "riskType"

    .line 51
    .line 52
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 53
    .line 54
    .line 55
    new-instance p0, Lizm;

    .line 56
    .line 57
    const-string v0, "AMBIGUOUS"

    .line 58
    .line 59
    const-string v1, "HARMFUL"

    .line 60
    .line 61
    const-string v2, "NOT_APPLICABLE"

    .line 62
    .line 63
    const-string v3, "SAFE"

    .line 64
    .line 65
    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    .line 66
    .line 67
    .line 68
    move-result-object v0

    .line 69
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 70
    .line 71
    .line 72
    move-result-object v0

    .line 73
    const-string v1, "com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.Verdict"

    .line 74
    .line 75
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 76
    .line 77
    .line 78
    const-string v0, "verdict"

    .line 79
    .line 80
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 81
    .line 82
    .line 83
    new-instance p0, Lizm;

    .line 84
    .line 85
    const-string v0, "SCREEN_CONTENTS"

    .line 86
    .line 87
    const-string v1, "NOTIFICATION"

    .line 88
    .line 89
    filled-new-array {v1, v0}, [Ljava/lang/String;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 94
    .line 95
    .line 96
    move-result-object v0

    .line 97
    const-string v1, "com.google.android.apps.miphone.aiai.chronicle.data.storage.simplestorage.api.MessageSource"

    .line 98
    .line 99
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 100
    .line 101
    .line 102
    const-string v0, "lastMessageSource"

    .line 103
    .line 104
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 105
    .line 106
    .line 107
    const-string p0, "predictedValue"

    .line 108
    .line 109
    sget-object v0, Lizk;->c:Lizk;

    .line 110
    .line 111
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 112
    .line 113
    .line 114
    const-string p0, "modelVersion"

    .line 115
    .line 116
    sget-object v0, Lizx;->c:Lizx;

    .line 117
    .line 118
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 119
    .line 120
    .line 121
    sget-object p0, Locn;->a:Locn;

    .line 122
    .line 123
    return-object p0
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
