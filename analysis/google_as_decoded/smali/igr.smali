.class public final synthetic Ligr;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Llzc;


# direct methods
.method public synthetic constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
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


# virtual methods
.method public final a(Ljava/lang/Object;)Lman;
    .locals 0

    .line 1
    check-cast p1, Lkzi;

    .line 2
    .line 3
    invoke-virtual {p1}, Lkzi;->e()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    if-eqz p0, :cond_0

    .line 8
    .line 9
    sget p0, Liey;->a:I

    .line 10
    .line 11
    invoke-virtual {p1}, Lkzi;->b()Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    check-cast p0, Lman;

    .line 16
    .line 17
    const/4 p1, 0x0

    .line 18
    invoke-interface {p0, p1}, Lman;->cancel(Z)Z

    .line 19
    .line 20
    .line 21
    :cond_0
    sget-object p0, Lmai;->a:Lman;

    .line 22
    .line 23
    return-object p0
    .line 24
    .line 25
.end method
