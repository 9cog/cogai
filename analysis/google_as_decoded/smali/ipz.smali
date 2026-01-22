.class public final Lipz;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lioh;


# static fields
.field public static final a:Liog;


# instance fields
.field public final b:Ljava/util/Map;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    invoke-static {}, Liog;->i()Liof;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    sget v1, Lily;->c:I

    .line 6
    .line 7
    new-instance v1, Likq;

    .line 8
    .line 9
    const-string v2, "default"

    .line 10
    .line 11
    invoke-direct {v1, v2, v2}, Likq;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    invoke-virtual {v0, v1}, Liof;->d(Lily;)V

    .line 15
    .line 16
    .line 17
    invoke-virtual {v0}, Liof;->a()Liog;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    sput-object v0, Lipz;->a:Liog;

    .line 22
    .line 23
    return-void
    .line 24
    .line 25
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

.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashMap;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, Lipz;->b:Ljava/util/Map;

    .line 10
    .line 11
    return-void
    .line 12
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method


# virtual methods
.method public final a(Lily;)Liog;
    .locals 3

    .line 1
    iget-object v0, p0, Lipz;->b:Ljava/util/Map;

    .line 2
    .line 3
    monitor-enter v0

    .line 4
    :try_start_0
    iget-object p0, p0, Lipz;->b:Ljava/util/Map;

    .line 5
    .line 6
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    check-cast p0, Liqa;

    .line 11
    .line 12
    if-nez p0, :cond_0

    .line 13
    .line 14
    invoke-static {}, Liog;->i()Liof;

    .line 15
    .line 16
    .line 17
    move-result-object p0

    .line 18
    invoke-virtual {p0, p1}, Liof;->d(Lily;)V

    .line 19
    .line 20
    .line 21
    invoke-virtual {p0}, Liof;->a()Liog;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    goto :goto_0

    .line 26
    :cond_0
    iget-object p1, p0, Liqa;->i:Liog;

    .line 27
    .line 28
    if-nez p1, :cond_1

    .line 29
    .line 30
    invoke-static {}, Liog;->i()Liof;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    iget-wide v1, p0, Liqa;->e:J

    .line 35
    .line 36
    invoke-virtual {p1, v1, v2}, Liof;->c(J)V

    .line 37
    .line 38
    .line 39
    iget v1, p0, Liqa;->d:I

    .line 40
    .line 41
    invoke-virtual {p1, v1}, Liof;->e(I)V

    .line 42
    .line 43
    .line 44
    iget-object v1, p0, Liqa;->a:Lily;

    .line 45
    .line 46
    invoke-virtual {p1, v1}, Liof;->d(Lily;)V

    .line 47
    .line 48
    .line 49
    iget v1, p0, Liqa;->c:I

    .line 50
    .line 51
    invoke-virtual {p1, v1}, Liof;->b(I)V

    .line 52
    .line 53
    .line 54
    iget-wide v1, p0, Liqa;->b:J

    .line 55
    .line 56
    invoke-virtual {p1, v1, v2}, Liof;->f(J)V

    .line 57
    .line 58
    .line 59
    iget-object v1, p0, Liqa;->f:Ljava/lang/String;

    .line 60
    .line 61
    iput-object v1, p1, Liof;->b:Ljava/lang/String;

    .line 62
    .line 63
    iget v1, p0, Liqa;->h:I

    .line 64
    .line 65
    invoke-virtual {p1, v1}, Liof;->g(I)V

    .line 66
    .line 67
    .line 68
    iget-object v1, p0, Liqa;->g:Linc;

    .line 69
    .line 70
    iput-object v1, p1, Liof;->a:Linc;

    .line 71
    .line 72
    invoke-virtual {p1}, Liof;->a()Liog;

    .line 73
    .line 74
    .line 75
    move-result-object p1

    .line 76
    iput-object p1, p0, Liqa;->i:Liog;

    .line 77
    .line 78
    :cond_1
    iget-object p0, p0, Liqa;->i:Liog;

    .line 79
    .line 80
    :goto_0
    monitor-exit v0

    .line 81
    return-object p0

    .line 82
    :catchall_0
    move-exception p0

    .line 83
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    throw p0
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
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

.method public final b(Lily;)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
    .line 3
    .line 4
    .line 5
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method

.method public final c(Lily;I)V
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    throw p0
    .line 3
    .line 4
    .line 5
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
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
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
.end method
