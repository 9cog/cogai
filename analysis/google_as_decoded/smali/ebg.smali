.class public final synthetic Lebg;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lbqk;


# instance fields
.field public final synthetic a:Lbod;


# direct methods
.method public synthetic constructor <init>(Lbod;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lebg;->a:Lbod;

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
.method public final a(Ldyw;)V
    .locals 1

    .line 1
    check-cast p1, Lebh;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object v0, p1, Lebh;->b:Llgq;

    .line 6
    .line 7
    invoke-virtual {v0}, Llgq;->isEmpty()Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-nez v0, :cond_0

    .line 12
    .line 13
    iget-object p0, p0, Lebg;->a:Lbod;

    .line 14
    .line 15
    iget-object p1, p1, Lebh;->b:Llgq;

    .line 16
    .line 17
    invoke-interface {p0, p1}, Lbod;->b(Llgq;)V

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
