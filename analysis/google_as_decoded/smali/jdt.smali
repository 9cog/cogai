.class final Ljdt;
.super Logp;
.source "PG"

# interfaces
.implements Loft;


# static fields
.field public static final a:Ljdt;

.field public static final b:Ljdt;

.field public static final c:Ljdt;


# instance fields
.field private final synthetic d:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljdt;

    .line 2
    .line 3
    const/4 v1, 0x2

    .line 4
    invoke-direct {v0, v1}, Ljdt;-><init>(I)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Ljdt;->c:Ljdt;

    .line 8
    .line 9
    new-instance v0, Ljdt;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Ljdt;-><init>(I)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Ljdt;->b:Ljdt;

    .line 16
    .line 17
    new-instance v0, Ljdt;

    .line 18
    .line 19
    const/4 v1, 0x0

    .line 20
    invoke-direct {v0, v1}, Ljdt;-><init>(I)V

    .line 21
    .line 22
    .line 23
    sput-object v0, Ljdt;->a:Ljdt;

    .line 24
    .line 25
    return-void
    .line 26
    .line 27
    .line 28
    .line 29
    .line 30
    .line 31
    .line 32
    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    .line 38
    .line 39
    .line 40
    .line 41
    .line 42
    .line 43
    .line 44
    .line 45
    .line 46
    .line 47
    .line 48
    .line 49
    .line 50
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method

.method public constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, Ljdt;->d:I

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
    iget p0, p0, Ljdt;->d:I

    .line 2
    .line 3
    const-string v0, "$this$dataTypeDescriptor"

    .line 4
    .line 5
    if-eqz p0, :cond_1

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eq p0, v1, :cond_0

    .line 9
    .line 10
    check-cast p1, Lizc;

    .line 11
    .line 12
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    .line 14
    .line 15
    const-string p0, "version"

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
    const-string p0, "conversationTitle"

    .line 30
    .line 31
    sget-object v0, Lizx;->c:Lizx;

    .line 32
    .line 33
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 34
    .line 35
    .line 36
    new-instance p0, Lizq;

    .line 37
    .line 38
    sget v0, Logx;->a:I

    .line 39
    .line 40
    new-instance v0, Logj;

    .line 41
    .line 42
    const-class v1, Ljdr;

    .line 43
    .line 44
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 45
    .line 46
    .line 47
    sget-object v1, Ljdt;->a:Ljdt;

    .line 48
    .line 49
    const-string v2, "com.google.android.libraries.pcc.chronicle.datahub.people.PeopleSuggestLabel.Event"

    .line 50
    .line 51
    invoke-virtual {p1, v2, v0, v1}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 52
    .line 53
    .line 54
    move-result-object v0

    .line 55
    invoke-direct {p0, v0}, Lizq;-><init>(Lhie;)V

    .line 56
    .line 57
    .line 58
    const-string v0, "events"

    .line 59
    .line 60
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 61
    .line 62
    .line 63
    sget-object p0, Locn;->a:Locn;

    .line 64
    .line 65
    return-object p0

    .line 66
    :cond_0
    check-cast p1, Lizc;

    .line 67
    .line 68
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 69
    .line 70
    .line 71
    const-string p0, "seconds"

    .line 72
    .line 73
    sget-object v0, Lizr;->c:Lizr;

    .line 74
    .line 75
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 76
    .line 77
    .line 78
    const-string p0, "nanos"

    .line 79
    .line 80
    sget-object v0, Lizp;->c:Lizp;

    .line 81
    .line 82
    invoke-virtual {p1, p0, v0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 83
    .line 84
    .line 85
    sget-object p0, Locn;->a:Locn;

    .line 86
    .line 87
    return-object p0

    .line 88
    :cond_1
    check-cast p1, Lizc;

    .line 89
    .line 90
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 91
    .line 92
    .line 93
    new-instance p0, Lizm;

    .line 94
    .line 95
    const-string v0, "SENT_MSG"

    .line 96
    .line 97
    const-string v1, "RECEIVED_MSG"

    .line 98
    .line 99
    const-string v2, "EVENT_TYPE_UNKNOWN"

    .line 100
    .line 101
    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    .line 102
    .line 103
    .line 104
    move-result-object v0

    .line 105
    invoke-static {v0}, Lobr;->P([Ljava/lang/Object;)Ljava/util/List;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    const-string v1, "com.google.android.libraries.pcc.chronicle.datahub.people.PeopleSuggestLabel.Event.EventType"

    .line 110
    .line 111
    invoke-direct {p0, v1, v0}, Lizm;-><init>(Ljava/lang/String;Ljava/util/List;)V

    .line 112
    .line 113
    .line 114
    const-string v0, "eventType"

    .line 115
    .line 116
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 117
    .line 118
    .line 119
    sget p0, Logx;->a:I

    .line 120
    .line 121
    new-instance p0, Logj;

    .line 122
    .line 123
    const-class v0, Lmqg;

    .line 124
    .line 125
    invoke-direct {p0, v0}, Logj;-><init>(Ljava/lang/Class;)V

    .line 126
    .line 127
    .line 128
    sget-object v0, Ljdt;->b:Ljdt;

    .line 129
    .line 130
    const-string v1, "google.protobuf.Timestamp"

    .line 131
    .line 132
    invoke-virtual {p1, v1, p0, v0}, Lizc;->k(Ljava/lang/String;Lohn;Loft;)Lhie;

    .line 133
    .line 134
    .line 135
    move-result-object p0

    .line 136
    const-string v0, "eventTime"

    .line 137
    .line 138
    invoke-virtual {p1, v0, p0}, Lizc;->l(Ljava/lang/String;Lhie;)V

    .line 139
    .line 140
    .line 141
    sget-object p0, Locn;->a:Locn;

    .line 142
    .line 143
    return-object p0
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
