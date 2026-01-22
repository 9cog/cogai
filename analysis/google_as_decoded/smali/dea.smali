.class public final synthetic Ldea;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lkza;


# instance fields
.field public final synthetic a:Lded;


# direct methods
.method public synthetic constructor <init>(Lded;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Ldea;->a:Lded;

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
.method public final a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    .line 1
    check-cast p1, Ljava/lang/Void;

    .line 2
    .line 3
    iget-object p0, p0, Ldea;->a:Lded;

    .line 4
    .line 5
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lded;->h:Ldeo;

    .line 7
    .line 8
    iget-object v0, p0, Lded;->l:Lnzn;

    .line 9
    .line 10
    iget-object v1, v0, Lnzn;->c:Ljava/lang/Object;

    .line 11
    .line 12
    new-instance v2, Ljava/util/ArrayList;

    .line 13
    .line 14
    invoke-interface {v1}, Ljava/util/concurrent/ConcurrentMap;->values()Ljava/util/Collection;

    .line 15
    .line 16
    .line 17
    move-result-object v1

    .line 18
    invoke-direct {v2, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 19
    .line 20
    .line 21
    iget-object v0, v0, Lnzn;->c:Ljava/lang/Object;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/concurrent/ConcurrentMap;->clear()V

    .line 24
    .line 25
    .line 26
    new-instance v0, Ldhm;

    .line 27
    .line 28
    invoke-direct {v0}, Ldhm;-><init>()V

    .line 29
    .line 30
    .line 31
    invoke-static {v2, v0}, Lj$/util/Collection$-EL;->forEach(Ljava/util/Collection;Ljava/util/function/Consumer;)V

    .line 32
    .line 33
    .line 34
    iget-object v0, p0, Lded;->i:Ldhg;

    .line 35
    .line 36
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    invoke-interface {v0}, Ldhg;->b()V

    .line 40
    .line 41
    .line 42
    iput-object p1, p0, Lded;->i:Ldhg;

    .line 43
    .line 44
    iget-object v0, p0, Lded;->g:Lixb;

    .line 45
    .line 46
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    invoke-interface {v0}, Lixb;->b()V

    .line 50
    .line 51
    .line 52
    iput-object p1, p0, Lded;->g:Lixb;

    .line 53
    .line 54
    iget-object p0, p0, Lded;->a:Lihp;

    .line 55
    .line 56
    invoke-virtual {p0}, Lihp;->d()V

    .line 57
    .line 58
    .line 59
    return-object p1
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
