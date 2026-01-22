.class final Lnwv;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lngn;


# instance fields
.field final synthetic a:Lnxf;


# direct methods
.method public constructor <init>(Lnxf;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lnwv;->a:Lnxf;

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
.method public final a(Lngt;)V
    .locals 2

    .line 1
    invoke-static {p1}, Logl;->R(Lngt;)Lnkf;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    sget-object v0, Lnkf;->e:Lnkf;

    .line 6
    .line 7
    iget-object v0, v0, Lnkf;->n:Lnkc;

    .line 8
    .line 9
    iget-object v1, p1, Lnkf;->n:Lnkc;

    .line 10
    .line 11
    invoke-virtual {v0, v1}, Lnkc;->equals(Ljava/lang/Object;)Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    if-eqz v0, :cond_0

    .line 16
    .line 17
    iget-object p0, p0, Lnwv;->a:Lnxf;

    .line 18
    .line 19
    invoke-interface {p0, p1}, Lnxf;->c(Lnkf;)V

    .line 20
    .line 21
    .line 22
    :cond_0
    return-void
    .line 23
    .line 24
    .line 25
.end method
