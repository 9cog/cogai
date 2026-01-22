.class public final Levm;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lned;


# direct methods
.method public static b(Landroid/content/Context;)Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase;
    .locals 3

    .line 1
    sget-object v0, Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase;->m:Laij;

    .line 2
    .line 3
    invoke-static {p0}, Logo;->b(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p0, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    const-string v0, "getApplicationContext(...)"

    .line 16
    .line 17
    invoke-static {p0, v0}, Logo;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    const-class v0, Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase;

    .line 21
    .line 22
    const-string v1, "cell_db"

    .line 23
    .line 24
    invoke-static {p0, v0, v1}, Lxf;->f(Landroid/content/Context;Ljava/lang/Class;Ljava/lang/String;)Lagm;

    .line 25
    .line 26
    .line 27
    move-result-object p0

    .line 28
    const/4 v0, 0x5

    .line 29
    new-array v0, v0, [Laij;

    .line 30
    .line 31
    const/4 v1, 0x0

    .line 32
    sget-object v2, Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase;->m:Laij;

    .line 33
    .line 34
    aput-object v2, v0, v1

    .line 35
    .line 36
    const/4 v1, 0x1

    .line 37
    sget-object v2, Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase;->n:Laij;

    .line 38
    .line 39
    aput-object v2, v0, v1

    .line 40
    .line 41
    const/4 v1, 0x2

    .line 42
    sget-object v2, Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase;->o:Laij;

    .line 43
    .line 44
    aput-object v2, v0, v1

    .line 45
    .line 46
    const/4 v1, 0x3

    .line 47
    sget-object v2, Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase;->p:Laij;

    .line 48
    .line 49
    aput-object v2, v0, v1

    .line 50
    .line 51
    const/4 v1, 0x4

    .line 52
    sget-object v2, Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase;->q:Laij;

    .line 53
    .line 54
    aput-object v2, v0, v1

    .line 55
    .line 56
    invoke-virtual {p0, v0}, Lagm;->b([Laij;)V

    .line 57
    .line 58
    .line 59
    invoke-virtual {p0}, Lagm;->c()V

    .line 60
    .line 61
    .line 62
    invoke-virtual {p0}, Lagm;->a()Lagp;

    .line 63
    .line 64
    .line 65
    move-result-object p0

    .line 66
    check-cast p0, Lcom/google/android/apps/miphone/aiai/echo/cell/room/helpers/CellDatabase;

    .line 67
    .line 68
    invoke-static {p0}, Logl;->V(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    return-object p0
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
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


# virtual methods
.method public final bridge synthetic a()Ljava/lang/Object;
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
.end method
