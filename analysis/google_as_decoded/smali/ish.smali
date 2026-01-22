.class public final synthetic Lish;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzb;


# instance fields
.field public final synthetic a:Lism;

.field public final synthetic b:Ljava/lang/String;

.field public final synthetic c:Ljava/util/Set;


# direct methods
.method public synthetic constructor <init>(Lism;Ljava/lang/String;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lish;->a:Lism;

    .line 5
    .line 6
    iput-object p2, p0, Lish;->b:Ljava/lang/String;

    .line 7
    .line 8
    iput-object p3, p0, Lish;->c:Ljava/util/Set;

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
.method public final a()Lman;
    .locals 7

    .line 1
    iget-object v0, p0, Lish;->a:Lism;

    .line 2
    .line 3
    iget-object v1, v0, Lism;->g:Ljava/util/Map;

    .line 4
    .line 5
    iget-object v2, p0, Lish;->b:Ljava/lang/String;

    .line 6
    .line 7
    invoke-interface {v1, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v1

    .line 11
    check-cast v1, Lisv;

    .line 12
    .line 13
    if-eqz v1, :cond_0

    .line 14
    .line 15
    invoke-virtual {v1}, Lisv;->a()V

    .line 16
    .line 17
    .line 18
    sget-object v1, Lilj;->a:Llph;

    .line 19
    .line 20
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 21
    .line 22
    .line 23
    move-result-object v1

    .line 24
    const-string v3, "cancel"

    .line 25
    .line 26
    const/16 v4, 0x16e

    .line 27
    .line 28
    const-string v5, "com/google/android/libraries/micore/superpacks/packs/Packs"

    .line 29
    .line 30
    const-string v6, "Packs.java"

    .line 31
    .line 32
    invoke-interface {v1, v5, v3, v4, v6}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    check-cast v1, Llpe;

    .line 37
    .line 38
    const-string v3, "There was a previous request pending for %s"

    .line 39
    .line 40
    invoke-interface {v1, v3, v2}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    :cond_0
    iget-object p0, p0, Lish;->c:Ljava/util/Set;

    .line 44
    .line 45
    invoke-static {}, Ljava/util/Collections;->emptySet()Ljava/util/Set;

    .line 46
    .line 47
    .line 48
    move-result-object v1

    .line 49
    invoke-virtual {v0, v2, v1, p0}, Lism;->b(Ljava/lang/String;Ljava/util/Set;Ljava/util/Set;)Lman;

    .line 50
    .line 51
    .line 52
    move-result-object p0

    .line 53
    return-object p0
    .line 54
    .line 55
    .line 56
    .line 57
    .line 58
    .line 59
.end method
