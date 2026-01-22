.class public final synthetic Ldqt;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:Ldqu;


# direct methods
.method public synthetic constructor <init>(Ldqu;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldqt;->a:Ldqu;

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
.method public final call()Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, Ldqt;->a:Ldqu;

    .line 2
    .line 3
    iget-object p0, p0, Ldqu;->b:Ljfj;

    .line 4
    .line 5
    invoke-interface {p0}, Ljfj;->a()I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    sget-object v0, Ldqu;->a:Llph;

    .line 10
    .line 11
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    const-string v1, "[DataCacheStorage] clearAllData triggered, %d entries removed."

    .line 16
    .line 17
    invoke-interface {v0, v1, p0}, Llpe;->t(Ljava/lang/String;I)V

    .line 18
    .line 19
    .line 20
    const/4 p0, 0x1

    .line 21
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0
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
