.class public final synthetic Liro;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# instance fields
.field public final synthetic a:Lily;

.field public final synthetic b:Lily;

.field public final synthetic c:Lino;

.field public final synthetic d:Losh;

.field private final synthetic e:I


# direct methods
.method public synthetic constructor <init>(Losh;Lily;Lily;Lino;I)V
    .locals 0

    .line 1
    iput p5, p0, Liro;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liro;->d:Losh;

    iput-object p2, p0, Liro;->a:Lily;

    iput-object p3, p0, Liro;->b:Lily;

    iput-object p4, p0, Liro;->c:Lino;

    return-void
.end method

.method public synthetic constructor <init>(Losh;Lino;Lily;Lily;I)V
    .locals 0

    .line 2
    iput p5, p0, Liro;->e:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Liro;->d:Losh;

    iput-object p2, p0, Liro;->c:Lino;

    iput-object p3, p0, Liro;->a:Lily;

    iput-object p4, p0, Liro;->b:Lily;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 9

    .line 1
    iget v0, p0, Liro;->e:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    iget-object v4, p0, Liro;->b:Lily;

    .line 9
    .line 10
    move-object v0, v4

    .line 11
    check-cast v0, Likq;

    .line 12
    .line 13
    iget-object v0, v0, Likq;->b:Ljava/lang/String;

    .line 14
    .line 15
    check-cast p1, Ljava/lang/Throwable;

    .line 16
    .line 17
    invoke-static {}, Lilh;->a()V

    .line 18
    .line 19
    .line 20
    iget-object v5, p0, Liro;->c:Lino;

    .line 21
    .line 22
    new-instance v0, Lirt;

    .line 23
    .line 24
    iget-object v1, p0, Liro;->d:Losh;

    .line 25
    .line 26
    iget-object v6, p0, Liro;->a:Lily;

    .line 27
    .line 28
    const/4 v8, 0x0

    .line 29
    move-object v2, v0

    .line 30
    move-object v3, v1

    .line 31
    move-object v7, p1

    .line 32
    invoke-direct/range {v2 .. v8}, Lirt;-><init>(Losh;Lily;Lino;Lily;Ljava/lang/Throwable;I)V

    .line 33
    .line 34
    .line 35
    iget-object p0, v1, Losh;->d:Ljava/lang/Object;

    .line 36
    .line 37
    check-cast p0, Lilm;

    .line 38
    .line 39
    invoke-virtual {p0, v0}, Lilm;->c(Lihn;)V

    .line 40
    .line 41
    .line 42
    invoke-static {p1}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 43
    .line 44
    .line 45
    move-result-object p0

    .line 46
    return-object p0

    .line 47
    :cond_0
    check-cast p1, Ljava/lang/Void;

    .line 48
    .line 49
    iget-object p1, p0, Liro;->b:Lily;

    .line 50
    .line 51
    iget-object v0, p0, Liro;->a:Lily;

    .line 52
    .line 53
    iget-object v1, p0, Liro;->c:Lino;

    .line 54
    .line 55
    iget-object p0, p0, Liro;->d:Losh;

    .line 56
    .line 57
    invoke-virtual {p0, v1, v0, p1}, Losh;->i(Lino;Lily;Lily;)V

    .line 58
    .line 59
    .line 60
    invoke-static {v1}, Losh;->k(Lino;)Lman;

    .line 61
    .line 62
    .line 63
    move-result-object p0

    .line 64
    return-object p0

    .line 65
    :cond_1
    check-cast p1, Ljava/lang/Throwable;

    .line 66
    .line 67
    iget-object v4, p0, Liro;->a:Lily;

    .line 68
    .line 69
    iget-object v1, p0, Liro;->d:Losh;

    .line 70
    .line 71
    iget-object v0, v1, Losh;->e:Ljava/lang/Object;

    .line 72
    .line 73
    check-cast v0, Lips;

    .line 74
    .line 75
    iget-object v0, v0, Lips;->e:Lioh;

    .line 76
    .line 77
    :try_start_0
    move-object v2, v0

    .line 78
    check-cast v2, Lipa;

    .line 79
    .line 80
    iget-object v2, v2, Lipa;->b:Liod;

    .line 81
    .line 82
    invoke-interface {v2}, Liod;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 83
    .line 84
    .line 85
    move-result-object v2

    .line 86
    const-string v3, "UPDATE file_metadata SET validation_count=validation_count+1 WHERE namespace=? AND name=?"

    .line 87
    .line 88
    move-object v5, v4

    .line 89
    check-cast v5, Likq;

    .line 90
    .line 91
    iget-object v5, v5, Likq;->a:Ljava/lang/String;

    .line 92
    .line 93
    move-object v6, v4

    .line 94
    check-cast v6, Likq;

    .line 95
    .line 96
    iget-object v6, v6, Likq;->b:Ljava/lang/String;

    .line 97
    .line 98
    filled-new-array {v5, v6}, [Ljava/lang/String;

    .line 99
    .line 100
    .line 101
    move-result-object v5

    .line 102
    invoke-virtual {v2, v3, v5}, Landroid/database/sqlite/SQLiteDatabase;->execSQL(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    .line 104
    .line 105
    iget-object v3, p0, Liro;->c:Lino;

    .line 106
    .line 107
    iget-object v2, p0, Liro;->b:Lily;

    .line 108
    .line 109
    iget-object p0, v1, Losh;->d:Ljava/lang/Object;

    .line 110
    .line 111
    new-instance v7, Lirt;

    .line 112
    .line 113
    const/4 v6, 0x1

    .line 114
    move-object v0, v7

    .line 115
    move-object v5, p1

    .line 116
    invoke-direct/range {v0 .. v6}, Lirt;-><init>(Losh;Lily;Lino;Lily;Ljava/lang/Throwable;I)V

    .line 117
    .line 118
    .line 119
    check-cast p0, Lilm;

    .line 120
    .line 121
    invoke-virtual {p0, v7}, Lilm;->c(Lihn;)V

    .line 122
    .line 123
    .line 124
    invoke-static {p1}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    return-object p0

    .line 129
    :catch_0
    move-exception p0

    .line 130
    check-cast v0, Lipa;

    .line 131
    .line 132
    iget-object p1, v0, Lipa;->b:Liod;

    .line 133
    .line 134
    new-instance v0, Ljava/io/IOException;

    .line 135
    .line 136
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 137
    .line 138
    .line 139
    move-result-object v1

    .line 140
    const-string v2, "SqliteFileMetadataTable#incrementValidationFailureCount, SQL update failed, name: "

    .line 141
    .line 142
    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 143
    .line 144
    .line 145
    move-result-object v1

    .line 146
    invoke-direct {v0, v1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 147
    .line 148
    .line 149
    invoke-interface {p1, v0}, Liod;->a(Ljava/io/IOException;)V

    .line 150
    .line 151
    .line 152
    throw v0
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
