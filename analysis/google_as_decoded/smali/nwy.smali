.class final Lnwy;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic a:Lnwz;


# direct methods
.method public constructor <init>(Lnwz;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnwy;->a:Lnwz;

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
.method public final run()V
    .locals 2

    .line 1
    sget-object v0, Lnkf;->c:Lnkf;

    .line 2
    .line 3
    const-string v1, "Handshake timeout exceeded"

    .line 4
    .line 5
    invoke-virtual {v0, v1}, Lnkf;->f(Ljava/lang/String;)Lnkf;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    iget-object p0, p0, Lnwy;->a:Lnwz;

    .line 10
    .line 11
    iget-object p0, p0, Lnwz;->a:Lnxh;

    .line 12
    .line 13
    invoke-interface {p0, v0}, Lnxh;->p(Lnkf;)V

    .line 14
    .line 15
    .line 16
    return-void
    .line 17
    .line 18
.end method
