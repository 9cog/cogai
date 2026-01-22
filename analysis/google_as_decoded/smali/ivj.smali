.class public final synthetic Livj;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lihn;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field private final synthetic b:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, Livj;->b:I

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Livj;->a:Ljava/lang/Object;

    .line 7
    .line 8
    return-void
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
.end method


# virtual methods
.method public final a(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget v0, p0, Livj;->b:I

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    const/4 v1, 0x1

    .line 6
    if-eq v0, v1, :cond_0

    .line 7
    .line 8
    check-cast p1, Livg;

    .line 9
    .line 10
    sget-object v0, Livl;->a:Lilm;

    .line 11
    .line 12
    iget-object p0, p0, Livj;->a:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p0, Ljava/lang/Throwable;

    .line 15
    .line 16
    invoke-interface {p1, p0}, Livg;->q(Ljava/lang/Throwable;)V

    .line 17
    .line 18
    .line 19
    return-void

    .line 20
    :cond_0
    check-cast p1, Livg;

    .line 21
    .line 22
    sget-object v0, Livl;->a:Lilm;

    .line 23
    .line 24
    iget-object p0, p0, Livj;->a:Ljava/lang/Object;

    .line 25
    .line 26
    check-cast p0, Ljava/lang/Throwable;

    .line 27
    .line 28
    invoke-interface {p1, p0}, Livg;->q(Ljava/lang/Throwable;)V

    .line 29
    .line 30
    .line 31
    return-void

    .line 32
    :cond_1
    check-cast p1, Livg;

    .line 33
    .line 34
    sget-object v0, Livl;->a:Lilm;

    .line 35
    .line 36
    iget-object p0, p0, Livj;->a:Ljava/lang/Object;

    .line 37
    .line 38
    check-cast p0, Liom;

    .line 39
    .line 40
    invoke-virtual {p0}, Liom;->f()Lily;

    .line 41
    .line 42
    .line 43
    invoke-virtual {p0}, Liom;->i()Llgq;

    .line 44
    .line 45
    .line 46
    move-result-object v0

    .line 47
    invoke-virtual {p0}, Liom;->g()Linc;

    .line 48
    .line 49
    .line 50
    move-result-object p0

    .line 51
    invoke-interface {p1, v0, p0}, Livg;->u(Ljava/util/List;Linc;)V

    .line 52
    .line 53
    .line 54
    return-void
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
