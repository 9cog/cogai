.class public final Lhpu;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lmaa;


# instance fields
.field final synthetic a:Lhpv;


# direct methods
.method public constructor <init>(Lhpv;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lhpu;->a:Lhpv;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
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


# virtual methods
.method public final a(Ljava/lang/Throwable;)V
    .locals 5

    .line 1
    sget-object v0, Lhpv;->a:Llob;

    .line 2
    .line 3
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Llnz;

    .line 8
    .line 9
    const-string v1, "onFailure"

    .line 10
    .line 11
    const/16 v2, 0x7f

    .line 12
    .line 13
    const-string v3, "com/google/android/libraries/assistant/soda/SodaAudioPusher$1"

    .line 14
    .line 15
    const-string v4, "SodaAudioPusher.java"

    .line 16
    .line 17
    invoke-interface {v0, v3, v1, v2, v4}, Llnz;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Llnz;

    .line 22
    .line 23
    const-string v1, "Failed with: %s"

    .line 24
    .line 25
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 26
    .line 27
    .line 28
    move-result-object v2

    .line 29
    invoke-interface {v0, v1, v2}, Llnz;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget-object v0, p0, Lhpu;->a:Lhpv;

    .line 33
    .line 34
    iget-object v0, v0, Lhpv;->f:Lmbc;

    .line 35
    .line 36
    invoke-virtual {v0, p1}, Lmbc;->n(Ljava/lang/Throwable;)Z

    .line 37
    .line 38
    .line 39
    iget-object p0, p0, Lhpu;->a:Lhpv;

    .line 40
    .line 41
    invoke-virtual {p0}, Lhpv;->a()V

    .line 42
    .line 43
    .line 44
    return-void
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
.end method

.method public final bridge synthetic b(Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p1, p0, Lhpu;->a:Lhpv;

    .line 4
    .line 5
    iget-object p1, p1, Lhpv;->f:Lmbc;

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Lmbc;->d(Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lhpu;->a:Lhpv;

    .line 12
    .line 13
    invoke-virtual {p0}, Lhpv;->a()V

    .line 14
    .line 15
    .line 16
    return-void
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
