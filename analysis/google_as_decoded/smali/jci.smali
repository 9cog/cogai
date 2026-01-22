.class final Ljci;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ljci;

.field public static final b:Ljci;


# instance fields
.field private final synthetic c:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljci;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Ljci;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ljci;->b:Ljci;

    .line 8
    .line 9
    new-instance v0, Ljci;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Ljci;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ljci;->a:Ljci;

    .line 16
    .line 17
    return-void
    .line 18
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Ljci;->c:I

    .line 2
    .line 3
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Logp;-><init>(I)V

    .line 5
    .line 6
    .line 7
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method


# virtual methods
.method public final synthetic a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    iget p0, p0, Ljci;->c:I

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    check-cast p1, Lizc;

    .line 6
    .line 7
    invoke-static {p1}, Lhnd;->T(Lizc;)V

    .line 8
    .line 9
    .line 10
    sget-object p0, Locn;->a:Locn;

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    check-cast p1, Lizc;

    .line 14
    .line 15
    const-string p0, "$this$dataTypeDescriptor"

    .line 16
    .line 17
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    new-instance p0, Lizt;

    .line 21
    .line 22
    sget v0, Logx;->a:I

    .line 23
    .line 24
    new-instance v0, Logj;

    .line 25
    .line 26
    const-class v1, Ljcn;

    .line 27
    .line 28
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 29
    .line 30
    .line 31
    sget-object v1, Ljci;->b:Ljci;

    .line 32
    .line 33
    const-string v2, "com.google.android.libraries.pcc.chronicle.datahub.autofill.ViewId"

    .line 34
    .line 35
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 36
    .line 37
    .line 38
    move-result-object v0

    .line 39
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 40
    .line 41
    .line 42
    const-string v0, "componentName"

    .line 43
    .line 44
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 45
    .line 46
    .line 47
    new-instance p0, Lizq;

    .line 48
    .line 49
    sget-object v0, Lizx;->c:Lizx;

    .line 50
    .line 51
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 52
    .line 53
    .line 54
    const-string v0, "autofillId"

    .line 55
    .line 56
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 57
    .line 58
    .line 59
    new-instance p0, Lizt;

    .line 60
    .line 61
    new-instance v0, Lizm;

    .line 62
    .line 63
    const-string v1, "INPUT_FIELD_REMOVED"

    .line 64
    .line 65
    const-string v2, "ACTIVITY_REMOVED"

    .line 66
    .line 67
    const-string v3, "AUTOFILL_REQUEST"

    .line 68
    .line 69
    const-string v4, "INPUT_FIELD_OBSERVED"

    .line 70
    .line 71
    const-string v5, "INPUT_FIELD_TEXT_CHANGED"

    .line 72
    .line 73
    filled-new-array {v3, v4, v5, v1, v2}, [Ljava/lang/String;

    .line 74
    .line 75
    .line 76
    move-result-object v1

    .line 77
    invoke-static {v1}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 78
    .line 79
    .line 80
    move-result-object v1

    .line 81
    const-string v2, "com.google.android.libraries.pcc.chronicle.datahub.autofill.ScreenContextEvent.EventType"

    .line 82
    .line 83
    invoke-direct {v0, v2, v1}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 84
    .line 85
    .line 86
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 87
    .line 88
    .line 89
    const-string v0, "eventType"

    .line 90
    .line 91
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 92
    .line 93
    .line 94
    new-instance p0, Lizt;

    .line 95
    .line 96
    sget-object v0, Lizr;->c:Lizr;

    .line 97
    .line 98
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 99
    .line 100
    .line 101
    const-string v0, "eventTimestampMs"

    .line 102
    .line 103
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 104
    .line 105
    .line 106
    new-instance p0, Lizq;

    .line 107
    .line 108
    sget-object v0, Lizx;->c:Lizx;

    .line 109
    .line 110
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 111
    .line 112
    .line 113
    const-string v0, "textOnScreen"

    .line 114
    .line 115
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 116
    .line 117
    .line 118
    new-instance p0, Lizt;

    .line 119
    .line 120
    sget-object v0, Lizx;->c:Lizx;

    .line 121
    .line 122
    invoke-direct {p0, v0}, Lizt;-><init>(Lhie;)V

    .line 123
    .line 124
    .line 125
    const-string v0, "typedText"

    .line 126
    .line 127
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 128
    .line 129
    .line 130
    sget-object p0, Locn;->a:Locn;

    .line 131
    .line 132
    return-object p0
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
