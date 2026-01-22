.class public final Ljdu;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lizd;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    sget v0, Logx;->a:I

    .line 2
    .line 3
    new-instance v0, Logj;

    .line 4
    .line 5
    const-class v1, Ljds;

    .line 6
    .line 7
    invoke-direct {v0, v1}, Logj;-><init>(Ljava/lang/Class;)V

    .line 8
    .line 9
    .line 10
    sget-object v1, Ljdt;->c:Ljdt;

    .line 11
    .line 12
    const-string v2, "com.google.android.libraries.pcc.chronicle.datahub.people.PeopleSuggestLabel"

    .line 13
    .line 14
    invoke-static {v2, v0, v1}, Lhie;->m(Ljava/lang/String;Lohn;Loft;)Lizd;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Ljdu;->a:Lizd;

    .line 19
    .line 20
    new-instance v0, Ljax;

    .line 21
    .line 22
    const-string v1, "version"

    .line 23
    .line 24
    filled-new-array {v1}, [Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v1

    .line 28
    invoke-direct {v0, v2, v1}, Ljax;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    const-class v0, Ljds;

    .line 32
    .line 33
    const-class v1, Ljds;

    .line 34
    .line 35
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 36
    .line 37
    .line 38
    move-result v0

    .line 39
    if-eqz v0, :cond_0

    .line 40
    .line 41
    const-class v0, Ljava/lang/Long;

    .line 42
    .line 43
    const-class v1, Ljava/lang/Long;

    .line 44
    .line 45
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 46
    .line 47
    .line 48
    :cond_0
    new-instance v0, Ljax;

    .line 49
    .line 50
    const-string v1, "packageName"

    .line 51
    .line 52
    filled-new-array {v1}, [Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v1

    .line 56
    invoke-direct {v0, v2, v1}, Ljax;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 57
    .line 58
    .line 59
    const-class v0, Ljds;

    .line 60
    .line 61
    const-class v1, Ljds;

    .line 62
    .line 63
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v0

    .line 67
    if-eqz v0, :cond_1

    .line 68
    .line 69
    const-class v0, Ljava/lang/String;

    .line 70
    .line 71
    const-class v1, Ljava/lang/String;

    .line 72
    .line 73
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 74
    .line 75
    .line 76
    :cond_1
    new-instance v0, Ljax;

    .line 77
    .line 78
    const-string v1, "conversationTitle"

    .line 79
    .line 80
    filled-new-array {v1}, [Ljava/lang/String;

    .line 81
    .line 82
    .line 83
    move-result-object v1

    .line 84
    invoke-direct {v0, v2, v1}, Ljax;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 85
    .line 86
    .line 87
    const-class v0, Ljds;

    .line 88
    .line 89
    const-class v1, Ljds;

    .line 90
    .line 91
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 92
    .line 93
    .line 94
    move-result v0

    .line 95
    if-eqz v0, :cond_2

    .line 96
    .line 97
    const-class v0, Ljava/lang/String;

    .line 98
    .line 99
    const-class v1, Ljava/lang/String;

    .line 100
    .line 101
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    :cond_2
    new-instance v0, Ljax;

    .line 105
    .line 106
    const-string v1, "events"

    .line 107
    .line 108
    filled-new-array {v1}, [Ljava/lang/String;

    .line 109
    .line 110
    .line 111
    move-result-object v1

    .line 112
    invoke-direct {v0, v2, v1}, Ljax;-><init>(Ljava/lang/String;[Ljava/lang/String;)V

    .line 113
    .line 114
    .line 115
    const-class v0, Ljds;

    .line 116
    .line 117
    const-class v1, Ljds;

    .line 118
    .line 119
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v0

    .line 123
    if-eqz v0, :cond_3

    .line 124
    .line 125
    const-class v0, Ljava/util/List;

    .line 126
    .line 127
    const-class v1, Ljava/util/List;

    .line 128
    .line 129
    invoke-static {v0, v1}, Logo;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 130
    .line 131
    .line 132
    :cond_3
    return-void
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
.end method
