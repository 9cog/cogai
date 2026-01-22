.class public final synthetic Lfav;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lhel;


# instance fields
.field public final synthetic a:Lfbc;


# direct methods
.method public synthetic constructor <init>(Lfbc;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lfav;->a:Lfbc;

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
.method public final m(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    .line 1
    check-cast p1, Lgaa;

    .line 2
    .line 3
    iget-boolean p1, p1, Lgaa;->a:Z

    .line 4
    .line 5
    check-cast p2, Lgaa;

    .line 6
    .line 7
    iget-boolean p2, p2, Lgaa;->a:Z

    .line 8
    .line 9
    if-eq p1, p2, :cond_1

    .line 10
    .line 11
    iget-object p0, p0, Lfav;->a:Lfbc;

    .line 12
    .line 13
    invoke-virtual {p0}, Lfbc;->e()Z

    .line 14
    .line 15
    .line 16
    move-result p1

    .line 17
    if-eqz p1, :cond_0

    .line 18
    .line 19
    goto :goto_0

    .line 20
    :cond_0
    iget-object p1, p0, Lfbc;->b:Lokh;

    .line 21
    .line 22
    new-instance p2, Lfbb;

    .line 23
    .line 24
    const/4 v0, 0x0

    .line 25
    invoke-direct {p2, p0, v0}, Lfbb;-><init>(Lfbc;Loei;)V

    .line 26
    .line 27
    .line 28
    const/4 p0, 0x3

    .line 29
    invoke-static {p1, v0, v0, p2, p0}, Logl;->s(Lokh;Loeo;Loki;Lofx;I)Lolm;

    .line 30
    .line 31
    .line 32
    :cond_1
    :goto_0
    return-void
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
