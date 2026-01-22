.class public final Lobd;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lnjw;


# instance fields
.field public final a:Lobb;


# direct methods
.method public constructor <init>(Lobb;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lobd;->a:Lobb;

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
.method public final a(Lnjv;Lniy;)Lnxl;
    .locals 2

    .line 1
    move-object p2, p1

    .line 2
    check-cast p2, Lnwl;

    .line 3
    .line 4
    iget-object p2, p2, Lnwl;->b:Lnjc;

    .line 5
    .line 6
    iget-object p2, p2, Lnjc;->a:Lnjb;

    .line 7
    .line 8
    invoke-virtual {p2}, Lnjb;->a()Z

    .line 9
    .line 10
    .line 11
    move-result p2

    .line 12
    const-string v0, "asyncUnaryRequestCall is only for clientSendsOneMessage methods"

    .line 13
    .line 14
    invoke-static {p2, v0}, Lhgz;->ab(ZLjava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    new-instance p2, Loba;

    .line 18
    .line 19
    invoke-direct {p2, p1}, Loba;-><init>(Lnjv;)V

    .line 20
    .line 21
    .line 22
    sget v0, Lobq;->a:I

    .line 23
    .line 24
    move-object v0, p1

    .line 25
    check-cast v0, Lnwl;

    .line 26
    .line 27
    iget-object v0, v0, Lnwl;->a:Lnxf;

    .line 28
    .line 29
    const/4 v1, 0x2

    .line 30
    invoke-interface {v0, v1}, Lnxf;->g(I)V

    .line 31
    .line 32
    .line 33
    new-instance v0, Lobc;

    .line 34
    .line 35
    invoke-direct {v0, p0, p2, p1}, Lobc;-><init>(Lobd;Loba;Lnjv;)V

    .line 36
    .line 37
    .line 38
    return-object v0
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
