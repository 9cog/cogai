.class public final Lfke;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llgq;

.field public static final b:Llgq;

.field public static final c:Llgq;

.field public static final d:Llgq;

.field public static final e:Llgq;

.field public static final f:Llgq;

.field public static final g:Llgq;

.field public static final h:Llgq;

.field public static final i:Llgq;

.field public static final j:Llgq;

.field public static final k:Llgq;

.field public static final l:Llgq;

.field public static final m:Llgq;

.field public static final n:Llgq;


# instance fields
.field public final o:Z


# direct methods
.method static constructor <clinit>()V
    .locals 10

    .line 1
    const-string v7, "rt:SYSTEM_POINTER"

    .line 2
    .line 3
    const-string v8, "rt:SUGGEST"

    .line 4
    .line 5
    const-string v0, "rt:SHORTCUT"

    .line 6
    .line 7
    const-string v1, "rt:PEOPLE"

    .line 8
    .line 9
    const-string v2, "rt:ACTION"

    .line 10
    .line 11
    const-string v3, "rt:SETTING"

    .line 12
    .line 13
    const-string v4, "rt:PHOTO"

    .line 14
    .line 15
    const-string v5, "rt:PLAY"

    .line 16
    .line 17
    const-string v6, "rt:SCREENSHOT"

    .line 18
    .line 19
    invoke-static/range {v0 .. v8}, Llgq;->t(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llgq;

    .line 20
    .line 21
    .line 22
    move-result-object v0

    .line 23
    sput-object v0, Lfke;->a:Llgq;

    .line 24
    .line 25
    const-string v0, ""

    .line 26
    .line 27
    invoke-static {v0}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 28
    .line 29
    .line 30
    move-result-object v0

    .line 31
    sput-object v0, Lfke;->b:Llgq;

    .line 32
    .line 33
    const-string v0, "com.google.android.deskclock:start stopwatch"

    .line 34
    .line 35
    const-string v1, "com.google.android.deskclock:pause stopwatch"

    .line 36
    .line 37
    const-string v2, "com.google.android.deskclock:new alarm"

    .line 38
    .line 39
    const-string v3, "com.google.android.deskclock:new timer"

    .line 40
    .line 41
    invoke-static {v2, v3, v0, v1}, Llgq;->p(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llgq;

    .line 42
    .line 43
    .line 44
    move-result-object v0

    .line 45
    sput-object v0, Lfke;->c:Llgq;

    .line 46
    .line 47
    sget-object v0, Llmc;->a:Llgq;

    .line 48
    .line 49
    sput-object v0, Lfke;->d:Llgq;

    .line 50
    .line 51
    const-string v0, "com.google.android.gms.credential.manager.PasswordManagerActivity"

    .line 52
    .line 53
    const-string v1, "flashlight"

    .line 54
    .line 55
    invoke-static {v0, v1}, Llgq;->n(Ljava/lang/Object;Ljava/lang/Object;)Llgq;

    .line 56
    .line 57
    .line 58
    move-result-object v0

    .line 59
    sput-object v0, Lfke;->e:Llgq;

    .line 60
    .line 61
    const-string v0, "com.android.settings"

    .line 62
    .line 63
    invoke-static {v0}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 64
    .line 65
    .line 66
    move-result-object v0

    .line 67
    sput-object v0, Lfke;->f:Llgq;

    .line 68
    .line 69
    const-string v0, "files:1"

    .line 70
    .line 71
    invoke-static {v0}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 72
    .line 73
    .line 74
    move-result-object v0

    .line 75
    sput-object v0, Lfke;->g:Llgq;

    .line 76
    .line 77
    const-string v5, "downloads"

    .line 78
    .line 79
    const-string v6, "audio"

    .line 80
    .line 81
    const-string v1, "images"

    .line 82
    .line 83
    const-string v2, "videos"

    .line 84
    .line 85
    const-string v3, "documents"

    .line 86
    .line 87
    const-string v4, "documents & other"

    .line 88
    .line 89
    invoke-static/range {v1 .. v6}, Llgq;->r(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llgq;

    .line 90
    .line 91
    .line 92
    move-result-object v0

    .line 93
    sput-object v0, Lfke;->h:Llgq;

    .line 94
    .line 95
    sget-object v0, Llmc;->a:Llgq;

    .line 96
    .line 97
    sput-object v0, Lfke;->i:Llgq;

    .line 98
    .line 99
    const-string v8, "com.chrome.dev"

    .line 100
    .line 101
    const-string v9, "com.chrome.beta"

    .line 102
    .line 103
    const-string v1, "com.google.android.deskclock"

    .line 104
    .line 105
    const-string v2, "com.google.android.apps.walletnfcrel"

    .line 106
    .line 107
    const-string v3, "com.android.chrome"

    .line 108
    .line 109
    const-string v4, "com.google.android.keep"

    .line 110
    .line 111
    const-string v5, "com.google.commerce.tapandpay.dev"

    .line 112
    .line 113
    const-string v6, "com.google.android.apps.chrome"

    .line 114
    .line 115
    const-string v7, "com.chrome.canary"

    .line 116
    .line 117
    invoke-static/range {v1 .. v9}, Llgq;->t(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Llgq;

    .line 118
    .line 119
    .line 120
    move-result-object v0

    .line 121
    sput-object v0, Lfke;->j:Llgq;

    .line 122
    .line 123
    const-string v0, "keep notes:1"

    .line 124
    .line 125
    invoke-static {v0}, Llgq;->m(Ljava/lang/Object;)Llgq;

    .line 126
    .line 127
    .line 128
    move-result-object v0

    .line 129
    sput-object v0, Lfke;->k:Llgq;

    .line 130
    .line 131
    sget-object v0, Llmc;->a:Llgq;

    .line 132
    .line 133
    sput-object v0, Lfke;->l:Llgq;

    .line 134
    .line 135
    sput-object v0, Lfke;->m:Llgq;

    .line 136
    .line 137
    const-string v7, "choose"

    .line 138
    .line 139
    const-string v8, "search"

    .line 140
    .line 141
    const-string v1, "new"

    .line 142
    .line 143
    const-string v2, "create"

    .line 144
    .line 145
    const-string v3, "add"

    .line 146
    .line 147
    const-string v4, "text"

    .line 148
    .line 149
    const-string v5, "take"

    .line 150
    .line 151
    const-string v6, "a"

    .line 152
    .line 153
    filled-new-array/range {v1 .. v8}, [Ljava/lang/Object;

    .line 154
    .line 155
    .line 156
    move-result-object v0

    .line 157
    invoke-static {v0}, Llgq;->h([Ljava/lang/Object;)Llgq;

    .line 158
    .line 159
    .line 160
    move-result-object v0

    .line 161
    sput-object v0, Lfke;->n:Llgq;

    .line 162
    .line 163
    return-void
    .line 164
.end method

.method public constructor <init>(Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-boolean p1, p0, Lfke;->o:Z

    .line 5
    .line 6
    return-void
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
