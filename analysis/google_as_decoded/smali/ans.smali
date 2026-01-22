.class public final Lans;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lanb;


# static fields
.field public static volatile a:Lans;

.field public static final b:Ljava/util/concurrent/locks/ReentrantLock;


# instance fields
.field public final c:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final d:Lanm;

.field private final e:Lanr;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/concurrent/locks/ReentrantLock;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lans;->b:Ljava/util/concurrent/locks/ReentrantLock;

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

.method public constructor <init>(Landroid/content/Context;Lanm;)V
    .locals 4

    .line 1
    const-string v0, "applicationContext"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p2, p0, Lans;->d:Lanm;

    .line 10
    .line 11
    new-instance p1, Lanr;

    .line 12
    .line 13
    invoke-direct {p1, p0}, Lanr;-><init>(Lans;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, p0, Lans;->e:Lanr;

    .line 17
    .line 18
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 19
    .line 20
    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    .line 21
    .line 22
    .line 23
    iput-object v0, p0, Lans;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 24
    .line 25
    if-eqz p2, :cond_2

    .line 26
    .line 27
    const-string p0, "embeddingCallback"

    .line 28
    .line 29
    invoke-static {p1, p0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    iget-object p0, p2, Lanm;->c:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast p0, Laly;

    .line 35
    .line 36
    iget p0, p0, Laly;->a:I

    .line 37
    .line 38
    const/4 v0, 0x1

    .line 39
    if-ne p0, v0, :cond_0

    .line 40
    .line 41
    iget-object p0, p2, Lanm;->d:Ljava/lang/Object;

    .line 42
    .line 43
    iget-object v0, p2, Lanm;->a:Ljava/lang/Object;

    .line 44
    .line 45
    sget v1, Logx;->a:I

    .line 46
    .line 47
    new-instance v1, Logj;

    .line 48
    .line 49
    const-class v2, Ljava/util/List;

    .line 50
    .line 51
    invoke-direct {v1, v2}, Logj;-><init>(Ljava/lang/Class;)V

    .line 52
    .line 53
    .line 54
    new-instance v2, Lanl;

    .line 55
    .line 56
    invoke-direct {v2, p1, p2}, Lanl;-><init>(Lanp;Lanm;)V

    .line 57
    .line 58
    .line 59
    const-string p1, "obj"

    .line 60
    .line 61
    invoke-static {v0, p1}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 65
    .line 66
    .line 67
    move-result-object p1

    .line 68
    check-cast p0, Lamd;

    .line 69
    .line 70
    invoke-virtual {p0}, Lamd;->a()Ljava/lang/Class;

    .line 71
    .line 72
    .line 73
    move-result-object p2

    .line 74
    filled-new-array {p2}, [Ljava/lang/Class;

    .line 75
    .line 76
    .line 77
    move-result-object p2

    .line 78
    const-string v3, "setSplitInfoCallback"

    .line 79
    .line 80
    invoke-virtual {p1, v3, p2}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    .line 81
    .line 82
    .line 83
    move-result-object p1

    .line 84
    new-instance p2, Lamc;

    .line 85
    .line 86
    invoke-direct {p2, v1, v2}, Lamc;-><init>(Lohn;Loft;)V

    .line 87
    .line 88
    .line 89
    iget-object v1, p0, Lamd;->a:Ljava/lang/ClassLoader;

    .line 90
    .line 91
    invoke-virtual {p0}, Lamd;->a()Ljava/lang/Class;

    .line 92
    .line 93
    .line 94
    move-result-object p0

    .line 95
    filled-new-array {p0}, [Ljava/lang/Class;

    .line 96
    .line 97
    .line 98
    move-result-object p0

    .line 99
    invoke-static {v1, p0, p2}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    const-string p2, "newProxyInstance(...)"

    .line 104
    .line 105
    invoke-static {p0, p2}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 106
    .line 107
    .line 108
    filled-new-array {p0}, [Ljava/lang/Object;

    .line 109
    .line 110
    .line 111
    move-result-object p0

    .line 112
    invoke-virtual {p1, v0, p0}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 113
    .line 114
    .line 115
    goto :goto_0

    .line 116
    :cond_0
    const/4 v0, 0x2

    .line 117
    const/4 v1, 0x5

    .line 118
    if-lt p0, v0, :cond_1

    .line 119
    .line 120
    if-ge p0, v1, :cond_1

    .line 121
    .line 122
    invoke-virtual {p2, p1}, Lanm;->a(Lanp;)V

    .line 123
    .line 124
    .line 125
    goto :goto_0

    .line 126
    :cond_1
    if-lt p0, v1, :cond_2

    .line 127
    .line 128
    invoke-virtual {p2, p1}, Lanm;->a(Lanp;)V

    .line 129
    .line 130
    .line 131
    new-instance p0, Lanh;

    .line 132
    .line 133
    invoke-direct {p0, p1, p2}, Lanh;-><init>(Lanp;Lanm;)V

    .line 134
    .line 135
    .line 136
    iget-object p1, p2, Lanm;->a:Ljava/lang/Object;

    .line 137
    .line 138
    new-instance p2, Lani;

    .line 139
    .line 140
    invoke-direct {p2}, Lani;-><init>()V

    .line 141
    .line 142
    .line 143
    invoke-static {p1, p2, p0}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;Ljava/util/concurrent/Executor;Landroidx/window/extensions/core/util/function/Consumer;)V

    .line 144
    .line 145
    .line 146
    :cond_2
    :goto_0
    new-instance p0, Ljava/util/HashMap;

    .line 147
    .line 148
    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    .line 149
    .line 150
    .line 151
    return-void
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
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method


# virtual methods
.method public final a(Landroid/app/Activity;)Z
    .locals 1

    .line 1
    const-string v0, "activity"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lans;->d:Lanm;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    iget-object p0, p0, Lanm;->a:Ljava/lang/Object;

    .line 14
    .line 15
    invoke-static {p0, p1}, Lame$$ExternalSyntheticApiModelOutline0;->m(Landroidx/window/extensions/embedding/ActivityEmbeddingComponent;Landroid/app/Activity;)Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0
    .line 22
    .line 23
    .line 24
    .line 25
.end method
