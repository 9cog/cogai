.class public final synthetic Lipp;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lihn;


# instance fields
.field public final synthetic a:Lips;

.field public final synthetic b:Lily;

.field public final synthetic c:Lits;


# direct methods
.method public synthetic constructor <init>(Lips;Lily;Lits;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lipp;->a:Lips;

    .line 5
    .line 6
    iput-object p2, p0, Lipp;->b:Lily;

    .line 7
    .line 8
    iput-object p3, p0, Lipp;->c:Lits;

    .line 9
    .line 10
    return-void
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
    .line 51
    .line 52
    .line 53
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
    .line 70
    .line 71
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
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 7

    .line 1
    iget-object v0, p0, Lipp;->a:Lips;

    .line 2
    .line 3
    check-cast p1, Lipl;

    .line 4
    .line 5
    iget-object v1, p0, Lipp;->b:Lily;

    .line 6
    .line 7
    :try_start_0
    invoke-virtual {v0, v1}, Lips;->c(Lily;)Linc;

    .line 8
    .line 9
    .line 10
    move-result-object v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 11
    goto :goto_0

    .line 12
    :catch_0
    move-exception v2

    .line 13
    sget-object v3, Lilj;->a:Llph;

    .line 14
    .line 15
    invoke-virtual {v3}, Llns;->h()Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v3

    .line 19
    check-cast v3, Llpe;

    .line 20
    .line 21
    invoke-interface {v3, v2}, Llpe;->i(Ljava/lang/Throwable;)Lloq;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    check-cast v2, Llpe;

    .line 26
    .line 27
    const-string v3, "getSuperpackNameOrLog"

    .line 28
    .line 29
    const/16 v4, 0x444

    .line 30
    .line 31
    const-string v5, "com/google/android/libraries/micore/superpacks/gc/FileManager"

    .line 32
    .line 33
    const-string v6, "FileManager.java"

    .line 34
    .line 35
    invoke-interface {v2, v5, v3, v4, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 36
    .line 37
    .line 38
    move-result-object v2

    .line 39
    check-cast v2, Llpe;

    .line 40
    .line 41
    const-string v3, "Failed to get superpack name for \'%s\'"

    .line 42
    .line 43
    invoke-interface {v2, v3, v1}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 44
    .line 45
    .line 46
    const/4 v2, 0x0

    .line 47
    :goto_0
    iget-object p0, p0, Lipp;->c:Lits;

    .line 48
    .line 49
    invoke-virtual {v0, v1}, Lips;->j(Lily;)Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    invoke-interface {p1, v1, v2, v0, p0}, Lipl;->j(Lily;Linc;Ljava/lang/String;Lits;)V

    .line 54
    .line 55
    .line 56
    return-void
    .line 57
    .line 58
    .line 59
    .line 60
    .line 61
    .line 62
    .line 63
    .line 64
    .line 65
    .line 66
    .line 67
    .line 68
    .line 69
.end method
