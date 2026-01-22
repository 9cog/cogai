.class final Lgal;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Lgal;

.field public static final b:Lgal;


# instance fields
.field private final synthetic c:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lgal;

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {v0, v1}, Lgal;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lgal;->b:Lgal;

    .line 8
    .line 9
    new-instance v0, Lgal;

    .line 10
    .line 11
    const/4 v1, 0x0

    .line 12
    invoke-direct {v0, v1}, Lgal;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lgal;->a:Lgal;

    .line 16
    .line 17
    return-void
    .line 18
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Lgal;->c:I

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
    .locals 3

    .line 1
    iget p0, p0, Lgal;->c:I

    .line 2
    .line 3
    const-string v0, "$this$dataTypeDescriptor"

    .line 4
    .line 5
    if-eqz p0, :cond_0

    .line 6
    .line 7
    check-cast p1, Lizc;

    .line 8
    .line 9
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    new-instance p0, Lizm;

    .line 13
    .line 14
    const-string v0, "SENT_MSG"

    .line 15
    .line 16
    const-string v1, "RECEIVED_MSG"

    .line 17
    .line 18
    const-string v2, "TYPE_UNKNOWN"

    .line 19
    .line 20
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    const-string v1, "com.google.android.apps.miphone.aiai.people.common.pecan.PeopleSuggestLabel.EventType"

    .line 29
    .line 30
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 31
    .line 32
    .line 33
    const-string v0, "eventType"

    .line 34
    .line 35
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 36
    .line 37
    .line 38
    const-string p0, "eventTime"

    .line 39
    .line 40
    sget-object v0, Lizo;->c:Lizo;

    .line 41
    .line 42
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 43
    .line 44
    .line 45
    sget-object p0, Locn;->a:Locn;

    .line 46
    .line 47
    return-object p0

    .line 48
    :cond_0
    check-cast p1, Lizc;

    .line 49
    .line 50
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 51
    .line 52
    .line 53
    const-string p0, "version"

    .line 54
    .line 55
    sget-object v0, Lizr;->c:Lizr;

    .line 56
    .line 57
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 58
    .line 59
    .line 60
    const-string p0, "packageName"

    .line 61
    .line 62
    sget-object v0, Lizx;->c:Lizx;

    .line 63
    .line 64
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 65
    .line 66
    .line 67
    const-string p0, "conversationTitle"

    .line 68
    .line 69
    sget-object v0, Lizx;->c:Lizx;

    .line 70
    .line 71
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 72
    .line 73
    .line 74
    new-instance p0, Lizq;

    .line 75
    .line 76
    sget v0, Logx;->a:I

    .line 77
    .line 78
    new-instance v0, Logj;

    .line 79
    .line 80
    const-class v1, Lgai;

    .line 81
    .line 82
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 83
    .line 84
    .line 85
    sget-object v1, Lgal;->b:Lgal;

    .line 86
    .line 87
    const-string v2, "com.google.android.apps.miphone.aiai.people.common.pecan.PeopleSuggestLabel.Event"

    .line 88
    .line 89
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 94
    .line 95
    .line 96
    const-string v0, "events"

    .line 97
    .line 98
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 99
    .line 100
    .line 101
    sget-object p0, Locn;->a:Locn;

    .line 102
    .line 103
    return-object p0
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
