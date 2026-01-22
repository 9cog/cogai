.class public final Losh;
.super Ljava/lang/Object;
.source "PG"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 97
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReferenceArray;

    const/16 v1, 0x80

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;-><init>(I)V

    iput-object v0, p0, Losh;->a:Ljava/lang/Object;

    sget-object v0, Lojd;->a:Lojd;

    .line 98
    new-instance v1, Lojc;

    const/4 v2, 0x0

    invoke-direct {v1, v2, v0}, Lojc;-><init>(Ljava/lang/Object;Logl;)V

    iput-object v1, p0, Losh;->b:Ljava/lang/Object;

    sget-object v0, Lojd;->a:Lojd;

    .line 99
    new-instance v1, Loja;

    const/4 v2, 0x0

    invoke-direct {v1, v2, v0}, Loja;-><init>(ILogl;)V

    iput-object v1, p0, Losh;->c:Ljava/lang/Object;

    sget-object v0, Lojd;->a:Lojd;

    new-instance v1, Loja;

    invoke-direct {v1, v2, v0}, Loja;-><init>(ILogl;)V

    iput-object v1, p0, Losh;->d:Ljava/lang/Object;

    new-instance v1, Loja;

    invoke-direct {v1, v2, v0}, Loja;-><init>(ILogl;)V

    iput-object v1, p0, Losh;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 5

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/EnumMap;

    const-class v1, Lchz;

    invoke-direct {v0, v1}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    iput-object v0, p0, Losh;->d:Ljava/lang/Object;

    new-instance v1, Ljava/util/EnumMap;

    const-class v2, Lchz;

    .line 4
    invoke-direct {v1, v2}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    iput-object v1, p0, Losh;->a:Ljava/lang/Object;

    new-instance v2, Ljava/util/EnumMap;

    const-class v3, Lchz;

    .line 5
    invoke-direct {v2, v3}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    iput-object v2, p0, Losh;->c:Ljava/lang/Object;

    new-instance v3, Ljava/util/EnumMap;

    const-class v4, Lchz;

    .line 6
    invoke-direct {v3, v4}, Ljava/util/EnumMap;-><init>(Ljava/lang/Class;)V

    iput-object v3, p0, Losh;->b:Ljava/lang/Object;

    iput-object p1, p0, Losh;->e:Ljava/lang/Object;

    sget-object p0, Lchz;->e:Lchz;

    const p1, 0x7f130103

    .line 7
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v4, v0

    check-cast v4, Ljava/util/EnumMap;

    invoke-virtual {v0, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->d:Lchz;

    const p1, 0x7f130104

    .line 8
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v4, v0

    check-cast v4, Ljava/util/EnumMap;

    invoke-virtual {v0, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->c:Lchz;

    const p1, 0x7f130105

    .line 9
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v4, v0

    check-cast v4, Ljava/util/EnumMap;

    invoke-virtual {v0, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->b:Lchz;

    const p1, 0x7f13010e

    .line 10
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v4, v0

    check-cast v4, Ljava/util/EnumMap;

    invoke-virtual {v0, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->f:Lchz;

    const p1, 0x7f130111

    .line 11
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v4, v0

    check-cast v4, Ljava/util/EnumMap;

    invoke-virtual {v0, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->f:Lchz;

    const p1, 0x7f130089

    .line 12
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v1

    check-cast v0, Ljava/util/EnumMap;

    .line 13
    invoke-virtual {v1, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->d:Lchz;

    const p1, 0x7f130087

    .line 14
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v1

    check-cast v0, Ljava/util/EnumMap;

    .line 15
    invoke-virtual {v1, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->z:Lchz;

    const p1, 0x7f13008a

    .line 16
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v1

    check-cast v0, Ljava/util/EnumMap;

    .line 17
    invoke-virtual {v1, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->F:Lchz;

    const p1, 0x7f13008b

    .line 18
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v1

    check-cast v0, Ljava/util/EnumMap;

    .line 19
    invoke-virtual {v1, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->e:Lchz;

    const p1, 0x7f130086

    .line 20
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v1

    check-cast v0, Ljava/util/EnumMap;

    .line 21
    invoke-virtual {v1, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->c:Lchz;

    const p1, 0x7f130088

    .line 22
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v1

    check-cast v0, Ljava/util/EnumMap;

    .line 23
    invoke-virtual {v1, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->b:Lchz;

    const p1, 0x7f13010f

    .line 24
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v2

    check-cast v0, Ljava/util/EnumMap;

    .line 25
    invoke-virtual {v2, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->N:Lchz;

    const p1, 0x7f130106

    .line 26
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v2

    check-cast v0, Ljava/util/EnumMap;

    .line 27
    invoke-virtual {v2, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->C:Lchz;

    const p1, 0x7f130108

    .line 28
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v2

    check-cast v0, Ljava/util/EnumMap;

    .line 29
    invoke-virtual {v2, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->K:Lchz;

    const p1, 0x7f13010a

    .line 30
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v2

    check-cast v0, Ljava/util/EnumMap;

    .line 31
    invoke-virtual {v2, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->H:Lchz;

    const p1, 0x7f13010c

    .line 32
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v2

    check-cast v0, Ljava/util/EnumMap;

    .line 33
    invoke-virtual {v2, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->L:Lchz;

    const p1, 0x7f130112

    .line 34
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v2

    check-cast v0, Ljava/util/EnumMap;

    .line 35
    invoke-virtual {v2, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->E:Lchz;

    const p1, 0x7f130114

    .line 36
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v2

    check-cast v0, Ljava/util/EnumMap;

    .line 37
    invoke-virtual {v2, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->M:Lchz;

    const p1, 0x7f130116

    .line 38
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v2

    check-cast v0, Ljava/util/EnumMap;

    .line 39
    invoke-virtual {v2, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->b:Lchz;

    const p1, 0x7f130110

    .line 40
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v3

    check-cast v0, Ljava/util/EnumMap;

    .line 41
    invoke-virtual {v3, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->N:Lchz;

    const p1, 0x7f130107

    .line 42
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v3

    check-cast v0, Ljava/util/EnumMap;

    .line 43
    invoke-virtual {v3, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->C:Lchz;

    const p1, 0x7f130109

    .line 44
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v3

    check-cast v0, Ljava/util/EnumMap;

    .line 45
    invoke-virtual {v3, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->K:Lchz;

    const p1, 0x7f13010b

    .line 46
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v3

    check-cast v0, Ljava/util/EnumMap;

    .line 47
    invoke-virtual {v3, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->H:Lchz;

    const p1, 0x7f13010d

    .line 48
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v3

    check-cast v0, Ljava/util/EnumMap;

    .line 49
    invoke-virtual {v3, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->L:Lchz;

    const p1, 0x7f130113

    .line 50
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v3

    check-cast v0, Ljava/util/EnumMap;

    .line 51
    invoke-virtual {v3, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->E:Lchz;

    const p1, 0x7f130115

    .line 52
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v3

    check-cast v0, Ljava/util/EnumMap;

    .line 53
    invoke-virtual {v3, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p0, Lchz;->M:Lchz;

    const p1, 0x7f130117

    .line 54
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    move-object v0, v3

    check-cast v0, Ljava/util/EnumMap;

    .line 55
    invoke-virtual {v3, p0, p1}, Ljava/util/EnumMap;->put(Ljava/lang/Enum;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lavg;Lava;Lavg;Lavg;)V
    .locals 1

    .line 1
    const-string v0, "context"

    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Losh;->d:Ljava/lang/Object;

    iput-object p2, p0, Losh;->a:Ljava/lang/Object;

    iput-object p3, p0, Losh;->e:Ljava/lang/Object;

    iput-object p4, p0, Losh;->c:Ljava/lang/Object;

    iput-object p5, p0, Losh;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lbci;Lbcj;Lbcj;Lbcj;Lbcj;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Losh;->e:Ljava/lang/Object;

    iput-object p2, p0, Losh;->c:Ljava/lang/Object;

    iput-object p3, p0, Losh;->a:Ljava/lang/Object;

    iput-object p4, p0, Losh;->d:Ljava/lang/Object;

    iput-object p5, p0, Losh;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lips;Lmaq;Lpac;)V
    .locals 2

    .line 85
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Losh;->c:Ljava/lang/Object;

    sget-object v0, Llzj;->a:Llzj;

    new-instance v1, Lilm;

    .line 86
    invoke-direct {v1, v0}, Lilm;-><init>(Ljava/util/concurrent/Executor;)V

    iput-object v1, p0, Losh;->d:Ljava/lang/Object;

    iput-object p1, p0, Losh;->e:Ljava/lang/Object;

    iput-object p2, p0, Losh;->a:Ljava/lang/Object;

    iput-object p3, p0, Losh;->b:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/Collection;Lede;Lefu;)V
    .locals 8

    .line 61
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget v0, Llgq;->d:I

    new-instance v0, Llgl;

    .line 62
    invoke-direct {v0}, Llgl;-><init>()V

    new-instance v1, Llhx;

    .line 63
    invoke-direct {v1}, Llhx;-><init>()V

    new-instance v2, Ljava/util/HashSet;

    .line 64
    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    new-instance v3, Ljava/util/HashSet;

    .line 65
    invoke-direct {v3}, Ljava/util/HashSet;-><init>()V

    new-instance v4, Ljava/util/HashSet;

    .line 66
    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    .line 67
    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lgbc;

    iget-object v6, v5, Lgbc;->i:Lmoo;

    .line 68
    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_1

    iget-object v6, v5, Lgbc;->i:Lmoo;

    iget-object v7, p3, Lefu;->a:Ljava/lang/String;

    .line 69
    invoke-interface {v6, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_0

    :cond_1
    new-instance v6, Lfhq;

    .line 70
    invoke-direct {v6, v5, p2}, Lfhq;-><init>(Lgbc;Lede;)V

    .line 71
    invoke-virtual {v0, v6}, Llgl;->h(Ljava/lang/Object;)V

    iget-object v6, v5, Lgbc;->e:Lmoo;

    .line 72
    invoke-virtual {v1, v6}, Llhx;->i(Ljava/lang/Iterable;)V

    iget-object v6, v5, Lgbc;->c:Lmoo;

    .line 73
    invoke-static {v6, p2}, Ldor;->o(Ljava/util/Collection;Lede;)Llhz;

    move-result-object v6

    .line 74
    invoke-static {v6}, Ldor;->f(Ljava/util/Collection;)Ljava/util/Set;

    move-result-object v6

    .line 75
    invoke-interface {v2, v6}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    iget-boolean v7, v5, Lgbc;->f:Z

    if-eqz v7, :cond_2

    .line 76
    invoke-interface {v3, v6}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    :cond_2
    iget-object v5, v5, Lgbc;->d:Lmoo;

    .line 77
    invoke-static {v5, p2}, Ldor;->o(Ljava/util/Collection;Lede;)Llhz;

    move-result-object v5

    .line 78
    invoke-static {v5}, Ldor;->f(Ljava/util/Collection;)Ljava/util/Set;

    move-result-object v5

    .line 79
    invoke-interface {v4, v5}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    .line 80
    :cond_3
    invoke-virtual {v0}, Llgl;->g()Llgq;

    move-result-object p1

    iput-object p1, p0, Losh;->e:Ljava/lang/Object;

    .line 81
    invoke-virtual {v1}, Llhx;->g()Llhz;

    move-result-object p1

    iput-object p1, p0, Losh;->c:Ljava/lang/Object;

    .line 82
    invoke-static {v2}, Llgq;->j(Ljava/util/Collection;)Llgq;

    move-result-object p1

    iput-object p1, p0, Losh;->b:Ljava/lang/Object;

    .line 83
    invoke-static {v3}, Llgq;->j(Ljava/util/Collection;)Llgq;

    move-result-object p1

    iput-object p1, p0, Losh;->d:Ljava/lang/Object;

    .line 84
    invoke-static {v4}, Llgq;->j(Ljava/util/Collection;)Llgq;

    move-result-object p1

    iput-object p1, p0, Losh;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Ljava/util/Map;)V
    .locals 1

    const-string v0, "initialState"

    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Lobr;->H(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Losh;->b:Ljava/lang/Object;

    new-instance p1, Ljava/util/LinkedHashMap;

    .line 57
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Losh;->c:Ljava/lang/Object;

    new-instance p1, Ljava/util/LinkedHashMap;

    .line 58
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Losh;->e:Ljava/lang/Object;

    new-instance p1, Ljava/util/LinkedHashMap;

    .line 59
    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    iput-object p1, p0, Losh;->a:Ljava/lang/Object;

    new-instance p1, Lacl;

    invoke-direct {p1, p0}, Lacl;-><init>(Losh;)V

    iput-object p1, p0, Losh;->d:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lobt;Lobt;Lobt;Lobt;Lobt;)V
    .locals 0

    .line 92
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Losh;->e:Ljava/lang/Object;

    .line 93
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p2, p0, Losh;->d:Ljava/lang/Object;

    .line 94
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p3, p0, Losh;->c:Ljava/lang/Object;

    .line 95
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p4, p0, Losh;->b:Ljava/lang/Object;

    .line 96
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p5, p0, Losh;->a:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lobt;Lobt;Lobt;Lobt;Lobt;[B)V
    .locals 0

    .line 87
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Losh;->b:Ljava/lang/Object;

    .line 88
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p2, p0, Losh;->a:Ljava/lang/Object;

    .line 89
    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p3, p0, Losh;->e:Ljava/lang/Object;

    .line 90
    invoke-virtual {p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p4, p0, Losh;->c:Ljava/lang/Object;

    .line 91
    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p5, p0, Losh;->d:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>([B[B)V
    .locals 0

    .line 60
    sget-object p1, Lodd;->a:Lodd;

    invoke-direct {p0, p1}, Losh;-><init>(Ljava/util/Map;)V

    return-void
.end method

.method public static final k(Lino;)Lman;
    .locals 5

    .line 1
    sget-object v0, Lilj;->c:Llph;

    .line 2
    .line 3
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    const-string v1, "complete"

    .line 8
    .line 9
    const/16 v2, 0x2e0

    .line 10
    .line 11
    const-string v3, "com/google/android/libraries/micore/superpacks/packs/FetchPipeline"

    .line 12
    .line 13
    const-string v4, "FetchPipeline.java"

    .line 14
    .line 15
    invoke-interface {v0, v3, v1, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    check-cast v0, Llpe;

    .line 20
    .line 21
    const-string v1, "Successfully fetched pack %s"

    .line 22
    .line 23
    invoke-virtual {p0}, Lino;->o()Lily;

    .line 24
    .line 25
    .line 26
    move-result-object p0

    .line 27
    invoke-interface {v0, v1, p0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 28
    .line 29
    .line 30
    const/4 p0, 0x0

    .line 31
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    return-object p0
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

.method private final o(Lino;Ljava/io/File;Lily;Liru;)Lman;
    .locals 7

    .line 1
    iget-object v0, p0, Losh;->e:Ljava/lang/Object;

    .line 2
    .line 3
    invoke-virtual {p1}, Lino;->o()Lily;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    check-cast v0, Lips;

    .line 8
    .line 9
    invoke-virtual {v0, p3}, Lips;->a(Lily;)I

    .line 10
    .line 11
    .line 12
    move-result v0

    .line 13
    const/4 v2, 0x2

    .line 14
    if-le v0, v2, :cond_0

    .line 15
    .line 16
    new-instance p0, Link;

    .line 17
    .line 18
    sget-object p1, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 19
    .line 20
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    filled-new-array {v1, p2}, [Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object p2

    .line 28
    const-string p3, "Validation for pack %s has failed more times than maximum allowed of %d"

    .line 29
    .line 30
    invoke-static {p1, p3, p2}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    .line 31
    .line 32
    .line 33
    move-result-object p1

    .line 34
    invoke-direct {p0, p1}, Link;-><init>(Ljava/lang/String;)V

    .line 35
    .line 36
    .line 37
    invoke-static {p0}, Lmgb;->H(Ljava/lang/Throwable;)Lman;

    .line 38
    .line 39
    .line 40
    move-result-object p0

    .line 41
    return-object p0

    .line 42
    :cond_0
    iget-object v0, p4, Liru;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v0, Lirl;

    .line 45
    .line 46
    invoke-virtual {v0}, Lirl;->e()Llgy;

    .line 47
    .line 48
    .line 49
    move-result-object v0

    .line 50
    invoke-virtual {v0}, Llgy;->o()Llhz;

    .line 51
    .line 52
    .line 53
    move-result-object v0

    .line 54
    invoke-virtual {v0}, Llhz;->br()Llnq;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    move-object v1, p0

    .line 59
    move-object v3, p1

    .line 60
    move-object v4, p2

    .line 61
    move-object v5, p3

    .line 62
    move-object v6, p4

    .line 63
    invoke-virtual/range {v1 .. v6}, Losh;->g(Ljava/util/Iterator;Lino;Ljava/io/File;Lily;Liru;)Lman;

    .line 64
    .line 65
    .line 66
    move-result-object p0

    .line 67
    return-object p0
    .line 68
    .line 69
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method


# virtual methods
.method public final a()I
    .locals 1

    .line 1
    iget-object v0, p0, Losh;->c:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Loja;

    .line 4
    .line 5
    iget v0, v0, Loja;->b:I

    .line 6
    .line 7
    iget-object p0, p0, Losh;->d:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast p0, Loja;

    .line 10
    .line 11
    iget p0, p0, Loja;->b:I

    .line 12
    .line 13
    sub-int/2addr v0, p0

    .line 14
    return v0
    .line 15
    .line 16
    .line 17
    .line 18
.end method

.method public final b(Lkotlinx/coroutines/scheduling/Task;)Lkotlinx/coroutines/scheduling/Task;
    .locals 2

    .line 1
    invoke-virtual {p0}, Losh;->a()I

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const/16 v1, 0x7f

    .line 6
    .line 7
    if-ne v0, v1, :cond_0

    .line 8
    .line 9
    return-object p1

    .line 10
    :cond_0
    iget-boolean v0, p1, Lkotlinx/coroutines/scheduling/Task;->h:Z

    .line 11
    .line 12
    if-eqz v0, :cond_1

    .line 13
    .line 14
    iget-object v0, p0, Losh;->e:Ljava/lang/Object;

    .line 15
    .line 16
    check-cast v0, Loja;

    .line 17
    .line 18
    invoke-virtual {v0}, Loja;->b()I

    .line 19
    .line 20
    .line 21
    :cond_1
    iget-object v0, p0, Losh;->c:Ljava/lang/Object;

    .line 22
    .line 23
    check-cast v0, Loja;

    .line 24
    .line 25
    iget v0, v0, Loja;->b:I

    .line 26
    .line 27
    and-int/2addr v0, v1

    .line 28
    :goto_0
    iget-object v1, p0, Losh;->a:Ljava/lang/Object;

    .line 29
    .line 30
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 31
    .line 32
    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v1

    .line 36
    if-eqz v1, :cond_2

    .line 37
    .line 38
    invoke-static {}, Ljava/lang/Thread;->yield()V

    .line 39
    .line 40
    .line 41
    goto :goto_0

    .line 42
    :cond_2
    iget-object v1, p0, Losh;->a:Ljava/lang/Object;

    .line 43
    .line 44
    check-cast v1, Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 45
    .line 46
    invoke-virtual {v1, v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->lazySet(ILjava/lang/Object;)V

    .line 47
    .line 48
    .line 49
    iget-object p0, p0, Losh;->c:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, Loja;

    .line 52
    .line 53
    invoke-virtual {p0}, Loja;->b()I

    .line 54
    .line 55
    .line 56
    const/4 p0, 0x0

    .line 57
    return-object p0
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

.method public final c()Lkotlinx/coroutines/scheduling/Task;
    .locals 5

    .line 1
    :cond_0
    iget-object v0, p0, Losh;->d:Ljava/lang/Object;

    .line 2
    .line 3
    iget-object v1, p0, Losh;->c:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast v0, Loja;

    .line 6
    .line 7
    iget v0, v0, Loja;->b:I

    .line 8
    .line 9
    check-cast v1, Loja;

    .line 10
    .line 11
    iget v1, v1, Loja;->b:I

    .line 12
    .line 13
    sub-int v1, v0, v1

    .line 14
    .line 15
    const/4 v2, 0x0

    .line 16
    if-nez v1, :cond_1

    .line 17
    .line 18
    return-object v2

    .line 19
    :cond_1
    and-int/lit8 v1, v0, 0x7f

    .line 20
    .line 21
    iget-object v3, p0, Losh;->d:Ljava/lang/Object;

    .line 22
    .line 23
    add-int/lit8 v4, v0, 0x1

    .line 24
    .line 25
    check-cast v3, Loja;

    .line 26
    .line 27
    invoke-virtual {v3, v0, v4}, Loja;->c(II)Z

    .line 28
    .line 29
    .line 30
    move-result v0

    .line 31
    if-eqz v0, :cond_0

    .line 32
    .line 33
    iget-object v0, p0, Losh;->a:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 36
    .line 37
    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->getAndSet(ILjava/lang/Object;)Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v0

    .line 41
    check-cast v0, Lkotlinx/coroutines/scheduling/Task;

    .line 42
    .line 43
    if-eqz v0, :cond_0

    .line 44
    .line 45
    iget-boolean v1, v0, Lkotlinx/coroutines/scheduling/Task;->h:Z

    .line 46
    .line 47
    if-eqz v1, :cond_2

    .line 48
    .line 49
    iget-object p0, p0, Losh;->e:Ljava/lang/Object;

    .line 50
    .line 51
    check-cast p0, Loja;

    .line 52
    .line 53
    invoke-virtual {p0}, Loja;->a()I

    .line 54
    .line 55
    .line 56
    sget-boolean p0, Lokk;->a:Z

    .line 57
    .line 58
    :cond_2
    return-object v0
    .line 59
.end method

.method public final d(IZ)Lkotlinx/coroutines/scheduling/Task;
    .locals 5

    .line 1
    iget-object v0, p0, Losh;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 4
    .line 5
    and-int/lit8 p1, p1, 0x7f

    .line 6
    .line 7
    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 8
    .line 9
    .line 10
    move-result-object v0

    .line 11
    check-cast v0, Lkotlinx/coroutines/scheduling/Task;

    .line 12
    .line 13
    const/4 v1, 0x0

    .line 14
    if-eqz v0, :cond_3

    .line 15
    .line 16
    iget-boolean v2, v0, Lkotlinx/coroutines/scheduling/Task;->h:Z

    .line 17
    .line 18
    if-ne v2, p2, :cond_3

    .line 19
    .line 20
    iget-object v2, p0, Losh;->a:Ljava/lang/Object;

    .line 21
    .line 22
    :cond_0
    move-object v3, v2

    .line 23
    check-cast v3, Ljava/util/concurrent/atomic/AtomicReferenceArray;

    .line 24
    .line 25
    invoke-virtual {v3, p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->compareAndSet(ILjava/lang/Object;Ljava/lang/Object;)Z

    .line 26
    .line 27
    .line 28
    move-result v4

    .line 29
    if-eqz v4, :cond_2

    .line 30
    .line 31
    if-eqz p2, :cond_1

    .line 32
    .line 33
    iget-object p0, p0, Losh;->e:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast p0, Loja;

    .line 36
    .line 37
    invoke-virtual {p0}, Loja;->a()I

    .line 38
    .line 39
    .line 40
    :cond_1
    return-object v0

    .line 41
    :cond_2
    invoke-virtual {v3, p1}, Ljava/util/concurrent/atomic/AtomicReferenceArray;->get(I)Ljava/lang/Object;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    if-eq v3, v0, :cond_0

    .line 46
    .line 47
    :cond_3
    return-object v1
    .line 48
    .line 49
    .line 50
.end method

.method public final e(Lily;Lily;Lily;Liru;)Lman;
    .locals 10

    .line 1
    iget-object v0, p4, Liru;->a:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lirl;

    .line 4
    .line 5
    invoke-virtual {v0}, Lirl;->d()Liny;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v1}, Liny;->f()Lino;

    .line 10
    .line 11
    .line 12
    move-result-object v7

    .line 13
    iget-object v1, p0, Losh;->e:Ljava/lang/Object;

    .line 14
    .line 15
    check-cast v1, Lips;

    .line 16
    .line 17
    invoke-virtual {v1, p1}, Lips;->f(Lily;)Ljava/io/File;

    .line 18
    .line 19
    .line 20
    move-result-object v1

    .line 21
    invoke-virtual {v0}, Lirl;->b()Ling;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    iget-object v0, v0, Ling;->b:Ljava/lang/String;

    .line 26
    .line 27
    if-nez v0, :cond_0

    .line 28
    .line 29
    sget-object p2, Lilj;->c:Llph;

    .line 30
    .line 31
    invoke-virtual {p2}, Llpf;->l()Lloq;

    .line 32
    .line 33
    .line 34
    move-result-object p2

    .line 35
    const-string v0, "continueWithFetchedFile"

    .line 36
    .line 37
    const/16 v2, 0x1d2

    .line 38
    .line 39
    const-string v3, "com/google/android/libraries/micore/superpacks/packs/FetchPipeline"

    .line 40
    .line 41
    const-string v4, "FetchPipeline.java"

    .line 42
    .line 43
    invoke-interface {p2, v3, v0, v2, v4}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 44
    .line 45
    .line 46
    move-result-object p2

    .line 47
    check-cast p2, Llpe;

    .line 48
    .line 49
    invoke-virtual {v7}, Lino;->i()Ljava/lang/String;

    .line 50
    .line 51
    .line 52
    move-result-object v0

    .line 53
    const-string v2, "Pack %s does not require unpacking"

    .line 54
    .line 55
    invoke-interface {p2, v2, v0}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 56
    .line 57
    .line 58
    invoke-direct {p0, v7, v1, p1, p4}, Losh;->o(Lino;Ljava/io/File;Lily;Liru;)Lman;

    .line 59
    .line 60
    .line 61
    move-result-object p2

    .line 62
    new-instance p4, Liro;

    .line 63
    .line 64
    const/4 v0, 0x1

    .line 65
    move-object v2, p4

    .line 66
    move-object v3, p0

    .line 67
    move-object v4, v7

    .line 68
    move-object v5, p1

    .line 69
    move-object v6, p3

    .line 70
    move v7, v0

    .line 71
    invoke-direct/range {v2 .. v7}, Liro;-><init>(Losh;Lino;Lily;Lily;I)V

    .line 72
    .line 73
    .line 74
    iget-object p0, p0, Losh;->a:Ljava/lang/Object;

    .line 75
    .line 76
    invoke-static {p2, p4, p0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 77
    .line 78
    .line 79
    move-result-object p0

    .line 80
    return-object p0

    .line 81
    :cond_0
    invoke-direct {p0, v7, v1, p1, p4}, Losh;->o(Lino;Ljava/io/File;Lily;Liru;)Lman;

    .line 82
    .line 83
    .line 84
    move-result-object v0

    .line 85
    new-instance v1, Lirn;

    .line 86
    .line 87
    const/4 v9, 0x0

    .line 88
    move-object v2, v1

    .line 89
    move-object v3, p0

    .line 90
    move-object v4, p1

    .line 91
    move-object v5, p2

    .line 92
    move-object v6, p4

    .line 93
    move-object v8, p3

    .line 94
    invoke-direct/range {v2 .. v9}, Lirn;-><init>(Losh;Lily;Lily;Liru;Lino;Lily;I)V

    .line 95
    .line 96
    .line 97
    iget-object p0, p0, Losh;->a:Ljava/lang/Object;

    .line 98
    .line 99
    invoke-static {v0, v1, p0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 100
    .line 101
    .line 102
    move-result-object p0

    .line 103
    return-object p0
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
.end method

.method public final f(Liru;)Lman;
    .locals 17

    .line 1
    move-object/from16 v9, p0

    .line 2
    .line 3
    move-object/from16 v10, p1

    .line 4
    .line 5
    iget-object v0, v10, Liru;->a:Ljava/lang/Object;

    .line 6
    .line 7
    check-cast v0, Lirl;

    .line 8
    .line 9
    invoke-virtual {v0}, Lirl;->d()Liny;

    .line 10
    .line 11
    .line 12
    move-result-object v1

    .line 13
    invoke-virtual {v1}, Liny;->f()Lino;

    .line 14
    .line 15
    .line 16
    move-result-object v4

    .line 17
    invoke-virtual {v4}, Lino;->o()Lily;

    .line 18
    .line 19
    .line 20
    move-result-object v8

    .line 21
    invoke-virtual {v0}, Lirl;->b()Ling;

    .line 22
    .line 23
    .line 24
    move-result-object v1

    .line 25
    sget v2, Liln;->a:I

    .line 26
    .line 27
    iget-object v2, v9, Losh;->e:Ljava/lang/Object;

    .line 28
    .line 29
    check-cast v2, Lips;

    .line 30
    .line 31
    invoke-virtual {v2, v8}, Lips;->f(Lily;)Ljava/io/File;

    .line 32
    .line 33
    .line 34
    move-result-object v2

    .line 35
    invoke-virtual {v4}, Lino;->d()J

    .line 36
    .line 37
    .line 38
    move-result-wide v5

    .line 39
    invoke-virtual {v4}, Lino;->m()Z

    .line 40
    .line 41
    .line 42
    move-result v7

    .line 43
    const-string v3, "fetchOnePack"

    .line 44
    .line 45
    const-string v11, "com/google/android/libraries/micore/superpacks/packs/FetchPipeline"

    .line 46
    .line 47
    const-string v12, "FetchPipeline.java"

    .line 48
    .line 49
    if-eqz v7, :cond_2

    .line 50
    .line 51
    iget-object v13, v9, Losh;->e:Ljava/lang/Object;

    .line 52
    .line 53
    check-cast v13, Lips;

    .line 54
    .line 55
    iget-object v13, v13, Lips;->g:Lilg;

    .line 56
    .line 57
    invoke-virtual {v13, v2}, Lilg;->a(Ljava/io/File;)J

    .line 58
    .line 59
    .line 60
    move-result-wide v13

    .line 61
    cmp-long v15, v5, v13

    .line 62
    .line 63
    if-nez v15, :cond_0

    .line 64
    .line 65
    sget-object v0, Lilj;->c:Llph;

    .line 66
    .line 67
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 68
    .line 69
    .line 70
    move-result-object v0

    .line 71
    const/16 v1, 0x167

    .line 72
    .line 73
    invoke-interface {v0, v11, v3, v1, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 74
    .line 75
    .line 76
    move-result-object v0

    .line 77
    check-cast v0, Llpe;

    .line 78
    .line 79
    const-string v1, "Final file %s is already available"

    .line 80
    .line 81
    invoke-interface {v0, v1, v8}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 82
    .line 83
    .line 84
    invoke-static {v4}, Losh;->k(Lino;)Lman;

    .line 85
    .line 86
    .line 87
    move-result-object v0

    .line 88
    goto/16 :goto_1

    .line 89
    .line 90
    :cond_0
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 91
    .line 92
    .line 93
    move-result v2

    .line 94
    if-eqz v2, :cond_1

    .line 95
    .line 96
    sget-object v2, Lilj;->c:Llph;

    .line 97
    .line 98
    invoke-virtual {v2}, Llns;->h()Lloq;

    .line 99
    .line 100
    .line 101
    move-result-object v2

    .line 102
    check-cast v2, Llpe;

    .line 103
    .line 104
    const/16 v15, 0x16d

    .line 105
    .line 106
    invoke-interface {v2, v11, v3, v15, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 107
    .line 108
    .line 109
    move-result-object v2

    .line 110
    check-cast v2, Llpe;

    .line 111
    .line 112
    invoke-virtual {v8}, Lily;->e()Ljava/lang/String;

    .line 113
    .line 114
    .line 115
    move-result-object v15

    .line 116
    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 117
    .line 118
    .line 119
    move-result-object v13

    .line 120
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 121
    .line 122
    .line 123
    move-result-object v14

    .line 124
    move-object/from16 v16, v0

    .line 125
    .line 126
    const-string v0, "Final file %s is found with %d bytes, expected: %d"

    .line 127
    .line 128
    invoke-interface {v2, v0, v15, v13, v14}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 129
    .line 130
    .line 131
    goto :goto_0

    .line 132
    :cond_1
    move-object/from16 v16, v0

    .line 133
    .line 134
    goto :goto_0

    .line 135
    :cond_2
    move-object/from16 v16, v0

    .line 136
    .line 137
    invoke-virtual {v2}, Ljava/io/File;->exists()Z

    .line 138
    .line 139
    .line 140
    move-result v0

    .line 141
    if-eqz v0, :cond_3

    .line 142
    .line 143
    sget-object v0, Lilj;->c:Llph;

    .line 144
    .line 145
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 146
    .line 147
    .line 148
    move-result-object v0

    .line 149
    const/16 v1, 0x177

    .line 150
    .line 151
    invoke-interface {v0, v11, v3, v1, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Llpe;

    .line 156
    .line 157
    const-string v1, "Final file %s is already available (size verification is off)"

    .line 158
    .line 159
    invoke-interface {v0, v1, v8}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v4}, Losh;->k(Lino;)Lman;

    .line 163
    .line 164
    .line 165
    move-result-object v0

    .line 166
    goto/16 :goto_1

    .line 167
    .line 168
    :cond_3
    :goto_0
    invoke-static {v8}, Liln;->b(Lily;)Lily;

    .line 169
    .line 170
    .line 171
    move-result-object v13

    .line 172
    iget-object v0, v9, Losh;->e:Ljava/lang/Object;

    .line 173
    .line 174
    check-cast v0, Lips;

    .line 175
    .line 176
    invoke-virtual {v0, v13}, Lips;->f(Lily;)Ljava/io/File;

    .line 177
    .line 178
    .line 179
    move-result-object v0

    .line 180
    if-eqz v7, :cond_5

    .line 181
    .line 182
    iget-object v2, v9, Losh;->e:Ljava/lang/Object;

    .line 183
    .line 184
    check-cast v2, Lips;

    .line 185
    .line 186
    iget-object v2, v2, Lips;->g:Lilg;

    .line 187
    .line 188
    invoke-virtual {v2, v0}, Lilg;->a(Ljava/io/File;)J

    .line 189
    .line 190
    .line 191
    move-result-wide v14

    .line 192
    cmp-long v2, v14, v5

    .line 193
    .line 194
    if-nez v2, :cond_4

    .line 195
    .line 196
    sget-object v0, Lilj;->c:Llph;

    .line 197
    .line 198
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 199
    .line 200
    .line 201
    move-result-object v0

    .line 202
    const/16 v1, 0x185

    .line 203
    .line 204
    invoke-interface {v0, v11, v3, v1, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 205
    .line 206
    .line 207
    move-result-object v0

    .line 208
    check-cast v0, Llpe;

    .line 209
    .line 210
    const-string v1, "Staged file %s is already available"

    .line 211
    .line 212
    invoke-interface {v0, v1, v13}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 213
    .line 214
    .line 215
    invoke-virtual {v9, v4, v13, v8}, Losh;->i(Lino;Lily;Lily;)V

    .line 216
    .line 217
    .line 218
    invoke-static {v4}, Losh;->k(Lino;)Lman;

    .line 219
    .line 220
    .line 221
    move-result-object v0

    .line 222
    goto/16 :goto_1

    .line 223
    .line 224
    :cond_4
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    .line 225
    .line 226
    .line 227
    move-result v0

    .line 228
    if-eqz v0, :cond_5

    .line 229
    .line 230
    sget-object v0, Lilj;->c:Llph;

    .line 231
    .line 232
    invoke-virtual {v0}, Llns;->f()Lloq;

    .line 233
    .line 234
    .line 235
    move-result-object v0

    .line 236
    check-cast v0, Llpe;

    .line 237
    .line 238
    const/16 v2, 0x18b

    .line 239
    .line 240
    invoke-interface {v0, v11, v3, v2, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 241
    .line 242
    .line 243
    move-result-object v0

    .line 244
    check-cast v0, Llpe;

    .line 245
    .line 246
    invoke-virtual {v13}, Lily;->e()Ljava/lang/String;

    .line 247
    .line 248
    .line 249
    move-result-object v2

    .line 250
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 251
    .line 252
    .line 253
    move-result-object v14

    .line 254
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 255
    .line 256
    .line 257
    move-result-object v5

    .line 258
    const-string v6, "Staged file %s is found with %d bytes, expected: %d, will ignore it and re-fetch it."

    .line 259
    .line 260
    invoke-interface {v0, v6, v2, v14, v5}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 261
    .line 262
    .line 263
    :cond_5
    iget-object v0, v1, Ling;->b:Ljava/lang/String;

    .line 264
    .line 265
    invoke-static {v8, v0}, Liln;->a(Lily;Ljava/lang/String;)Lily;

    .line 266
    .line 267
    .line 268
    move-result-object v5

    .line 269
    iget-object v0, v9, Losh;->e:Ljava/lang/Object;

    .line 270
    .line 271
    check-cast v0, Lips;

    .line 272
    .line 273
    invoke-virtual {v0, v5}, Lips;->f(Lily;)Ljava/io/File;

    .line 274
    .line 275
    .line 276
    move-result-object v6

    .line 277
    if-eqz v7, :cond_7

    .line 278
    .line 279
    iget-object v0, v9, Losh;->e:Ljava/lang/Object;

    .line 280
    .line 281
    check-cast v0, Lips;

    .line 282
    .line 283
    iget-object v0, v0, Lips;->g:Lilg;

    .line 284
    .line 285
    invoke-virtual {v0, v6}, Lilg;->a(Ljava/io/File;)J

    .line 286
    .line 287
    .line 288
    move-result-wide v0

    .line 289
    invoke-static {v4}, Lhgz;->m(Lino;)J

    .line 290
    .line 291
    .line 292
    move-result-wide v14

    .line 293
    cmp-long v2, v0, v14

    .line 294
    .line 295
    if-nez v2, :cond_6

    .line 296
    .line 297
    sget-object v0, Lilj;->c:Llph;

    .line 298
    .line 299
    invoke-virtual {v0}, Llpf;->l()Lloq;

    .line 300
    .line 301
    .line 302
    move-result-object v0

    .line 303
    const/16 v1, 0x19e

    .line 304
    .line 305
    invoke-interface {v0, v11, v3, v1, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 306
    .line 307
    .line 308
    move-result-object v0

    .line 309
    check-cast v0, Llpe;

    .line 310
    .line 311
    const-string v1, "Fetched file %s is available"

    .line 312
    .line 313
    invoke-interface {v0, v1, v5}, Llpe;->v(Ljava/lang/String;Ljava/lang/Object;)V

    .line 314
    .line 315
    .line 316
    invoke-virtual {v9, v5, v13, v8, v10}, Losh;->e(Lily;Lily;Lily;Liru;)Lman;

    .line 317
    .line 318
    .line 319
    move-result-object v0

    .line 320
    goto :goto_1

    .line 321
    :cond_6
    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    .line 322
    .line 323
    .line 324
    move-result v2

    .line 325
    if-eqz v2, :cond_7

    .line 326
    .line 327
    sget-object v2, Lilj;->c:Llph;

    .line 328
    .line 329
    invoke-virtual {v2}, Llns;->f()Lloq;

    .line 330
    .line 331
    .line 332
    move-result-object v2

    .line 333
    check-cast v2, Llpe;

    .line 334
    .line 335
    const/16 v10, 0x1a3

    .line 336
    .line 337
    invoke-interface {v2, v11, v3, v10, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 338
    .line 339
    .line 340
    move-result-object v2

    .line 341
    check-cast v2, Llpe;

    .line 342
    .line 343
    invoke-virtual {v5}, Lily;->e()Ljava/lang/String;

    .line 344
    .line 345
    .line 346
    move-result-object v10

    .line 347
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 348
    .line 349
    .line 350
    move-result-object v0

    .line 351
    invoke-static {v14, v15}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 352
    .line 353
    .line 354
    move-result-object v1

    .line 355
    const-string v14, "Fetched file %s is found with %d bytes, expected: %d, will resume fetching with  partial file."

    .line 356
    .line 357
    invoke-interface {v2, v14, v10, v0, v1}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 358
    .line 359
    .line 360
    :cond_7
    invoke-virtual/range {v16 .. v16}, Lirl;->c()Linj;

    .line 361
    .line 362
    .line 363
    move-result-object v0

    .line 364
    sget-object v1, Lilj;->c:Llph;

    .line 365
    .line 366
    invoke-virtual {v1}, Llpf;->l()Lloq;

    .line 367
    .line 368
    .line 369
    move-result-object v1

    .line 370
    const/16 v2, 0x1ad

    .line 371
    .line 372
    invoke-interface {v1, v11, v3, v2, v12}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 373
    .line 374
    .line 375
    move-result-object v1

    .line 376
    check-cast v1, Llpe;

    .line 377
    .line 378
    invoke-virtual {v4}, Lino;->i()Ljava/lang/String;

    .line 379
    .line 380
    .line 381
    move-result-object v2

    .line 382
    invoke-static {v6}, Lina;->g(Ljava/io/File;)Ljava/lang/String;

    .line 383
    .line 384
    .line 385
    move-result-object v3

    .line 386
    invoke-static {v0}, Lhfc;->p(Ljava/lang/Object;)Ljava/lang/String;

    .line 387
    .line 388
    .line 389
    move-result-object v10

    .line 390
    const-string v11, "Fetching pack %s to file %s with fetcher %s"

    .line 391
    .line 392
    invoke-interface {v1, v11, v2, v3, v10}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 393
    .line 394
    .line 395
    invoke-virtual/range {v16 .. v16}, Lirl;->g()Linh;

    .line 396
    .line 397
    .line 398
    move-result-object v1

    .line 399
    invoke-interface {v0, v4, v1, v6}, Linj;->d(Lino;Linh;Ljava/io/File;)Lman;

    .line 400
    .line 401
    .line 402
    move-result-object v0

    .line 403
    invoke-static {v0}, Lmgb;->J(Lman;)Lman;

    .line 404
    .line 405
    .line 406
    move-result-object v10

    .line 407
    new-instance v11, Lirp;

    .line 408
    .line 409
    move-object v0, v11

    .line 410
    move-object/from16 v1, p0

    .line 411
    .line 412
    move-object/from16 v2, p1

    .line 413
    .line 414
    move-object v3, v5

    .line 415
    move v5, v7

    .line 416
    move-object v7, v13

    .line 417
    invoke-direct/range {v0 .. v8}, Lirp;-><init>(Losh;Liru;Lily;Lino;ZLjava/io/File;Lily;Lily;)V

    .line 418
    .line 419
    .line 420
    iget-object v0, v9, Losh;->a:Ljava/lang/Object;

    .line 421
    .line 422
    invoke-static {v10, v11, v0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 423
    .line 424
    .line 425
    move-result-object v0

    .line 426
    :goto_1
    new-instance v1, Lirq;

    .line 427
    .line 428
    move-object/from16 v2, p1

    .line 429
    .line 430
    invoke-direct {v1, v9, v2}, Lirq;-><init>(Losh;Liru;)V

    .line 431
    .line 432
    .line 433
    iget-object v2, v9, Losh;->a:Ljava/lang/Object;

    .line 434
    .line 435
    const-class v3, Link;

    .line 436
    .line 437
    invoke-static {v0, v3, v1, v2}, Llxz;->h(Lman;Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 438
    .line 439
    .line 440
    move-result-object v0

    .line 441
    return-object v0
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
.end method

.method public final g(Ljava/util/Iterator;Lino;Ljava/io/File;Lily;Liru;)Lman;
    .locals 10

    .line 1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-nez v0, :cond_0

    .line 6
    .line 7
    const/4 p0, 0x0

    .line 8
    invoke-static {p0}, Lmgb;->I(Ljava/lang/Object;)Lman;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    return-object p0

    .line 13
    :cond_0
    invoke-virtual {p2}, Lino;->o()Lily;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    move-result-object v0

    .line 21
    check-cast v0, Ljava/util/Map$Entry;

    .line 22
    .line 23
    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    .line 24
    .line 25
    .line 26
    move-result-object v1

    .line 27
    check-cast v1, Liqn;

    .line 28
    .line 29
    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    move-result-object v0

    .line 33
    check-cast v0, Ljava/lang/String;

    .line 34
    .line 35
    sget-object v2, Lilj;->c:Llph;

    .line 36
    .line 37
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 38
    .line 39
    .line 40
    move-result-object v2

    .line 41
    const-string v4, "runValidators"

    .line 42
    .line 43
    const/16 v5, 0x279

    .line 44
    .line 45
    const-string v6, "com/google/android/libraries/micore/superpacks/packs/FetchPipeline"

    .line 46
    .line 47
    const-string v7, "FetchPipeline.java"

    .line 48
    .line 49
    invoke-interface {v2, v6, v4, v5, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 50
    .line 51
    .line 52
    move-result-object v2

    .line 53
    check-cast v2, Llpe;

    .line 54
    .line 55
    invoke-static {p3}, Lina;->g(Ljava/io/File;)Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v4

    .line 59
    invoke-static {v1}, Lhfc;->p(Ljava/lang/Object;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object v5

    .line 63
    const-string v6, "Validating fetched file %s with validator %s and scheme %s"

    .line 64
    .line 65
    invoke-interface {v2, v6, v4, v5, v0}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 66
    .line 67
    .line 68
    invoke-static {v0}, Lhgz;->at(Ljava/lang/Object;)V

    .line 69
    .line 70
    .line 71
    sget-object v2, Lilj;->a:Llph;

    .line 72
    .line 73
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 74
    .line 75
    .line 76
    move-result-object v2

    .line 77
    const-string v4, "validate"

    .line 78
    .line 79
    const/16 v5, 0x72

    .line 80
    .line 81
    const-string v6, "com/google/android/libraries/micore/superpacks/packs/ChecksumValidator"

    .line 82
    .line 83
    const-string v7, "ChecksumValidator.java"

    .line 84
    .line 85
    invoke-interface {v2, v6, v4, v5, v7}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 86
    .line 87
    .line 88
    move-result-object v2

    .line 89
    check-cast v2, Llpe;

    .line 90
    .line 91
    invoke-virtual {p2}, Lino;->o()Lily;

    .line 92
    .line 93
    .line 94
    move-result-object v4

    .line 95
    invoke-virtual {v4}, Lily;->e()Ljava/lang/String;

    .line 96
    .line 97
    .line 98
    move-result-object v4

    .line 99
    const-string v5, "Validating checksum for pack %s using scheme %s"

    .line 100
    .line 101
    invoke-interface {v2, v5, v4, v0}, Llpe;->G(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 102
    .line 103
    .line 104
    invoke-virtual {p2}, Lino;->o()Lily;

    .line 105
    .line 106
    .line 107
    move-result-object v2

    .line 108
    new-instance v4, Liqm;

    .line 109
    .line 110
    invoke-direct {v4, p2, v0, p3}, Liqm;-><init>(Lino;Ljava/lang/String;Ljava/io/File;)V

    .line 111
    .line 112
    .line 113
    iget-object v0, v1, Liqn;->a:Lnzn;

    .line 114
    .line 115
    invoke-virtual {v0, v2, v4}, Lnzn;->v(Ljava/lang/Object;Limw;)Lman;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    new-instance v7, Liro;

    .line 120
    .line 121
    const/4 v5, 0x0

    .line 122
    move-object v0, v7

    .line 123
    move-object v1, p0

    .line 124
    move-object v2, p4

    .line 125
    move-object v4, p2

    .line 126
    invoke-direct/range {v0 .. v5}, Liro;-><init>(Losh;Lily;Lily;Lino;I)V

    .line 127
    .line 128
    .line 129
    iget-object v0, p0, Losh;->a:Ljava/lang/Object;

    .line 130
    .line 131
    const-class v1, Ljava/lang/Throwable;

    .line 132
    .line 133
    invoke-static {v6, v1, v7, v0}, Llxz;->h(Lman;Ljava/lang/Class;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 134
    .line 135
    .line 136
    move-result-object v0

    .line 137
    new-instance v9, Lirn;

    .line 138
    .line 139
    const/4 v8, 0x2

    .line 140
    move-object v1, v9

    .line 141
    move-object v2, p0

    .line 142
    move-object v3, p5

    .line 143
    move-object v4, p1

    .line 144
    move-object v5, p2

    .line 145
    move-object v6, p3

    .line 146
    move-object v7, p4

    .line 147
    invoke-direct/range {v1 .. v8}, Lirn;-><init>(Losh;Liru;Ljava/util/Iterator;Lino;Ljava/io/File;Lily;I)V

    .line 148
    .line 149
    .line 150
    iget-object p0, p0, Losh;->a:Ljava/lang/Object;

    .line 151
    .line 152
    invoke-static {v0, v9, p0}, Llys;->h(Lman;Llzc;Ljava/util/concurrent/Executor;)Lman;

    .line 153
    .line 154
    .line 155
    move-result-object p0

    .line 156
    invoke-static {p0}, Lmgb;->J(Lman;)Lman;

    .line 157
    .line 158
    .line 159
    move-result-object p0

    .line 160
    return-object p0
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
    .line 501
    .line 502
    .line 503
    .line 504
    .line 505
    .line 506
    .line 507
    .line 508
    .line 509
    .line 510
    .line 511
    .line 512
    .line 513
    .line 514
    .line 515
    .line 516
    .line 517
    .line 518
    .line 519
    .line 520
    .line 521
    .line 522
    .line 523
    .line 524
    .line 525
    .line 526
    .line 527
    .line 528
    .line 529
    .line 530
.end method

.method public final h(Lily;Lily;Lino;)V
    .locals 5

    .line 1
    iget-object v0, p0, Losh;->e:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lips;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lips;->f(Lily;)Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, p2}, Lips;->f(Lily;)Ljava/io/File;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    invoke-virtual {v0, p1}, Lips;->i(Lily;)Ljava/lang/String;

    .line 14
    .line 15
    .line 16
    move-result-object v3

    .line 17
    invoke-virtual {v0, p2, v3}, Lips;->p(Lily;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {p3}, Lino;->e()Linc;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    if-eqz v0, :cond_0

    .line 25
    .line 26
    iget-object v3, p0, Losh;->e:Ljava/lang/Object;

    .line 27
    .line 28
    check-cast v3, Lips;

    .line 29
    .line 30
    invoke-virtual {v3, p2, v0}, Lips;->q(Lily;Linc;)V

    .line 31
    .line 32
    .line 33
    :cond_0
    invoke-virtual {p3}, Lino;->m()Z

    .line 34
    .line 35
    .line 36
    move-result v0

    .line 37
    if-eqz v0, :cond_1

    .line 38
    .line 39
    invoke-virtual {p3}, Lino;->d()J

    .line 40
    .line 41
    .line 42
    move-result-wide v3

    .line 43
    invoke-virtual {p0, v2, v3, v4}, Losh;->j(Ljava/io/File;J)V

    .line 44
    .line 45
    .line 46
    :cond_1
    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    .line 47
    .line 48
    .line 49
    move-result p2

    .line 50
    if-nez p2, :cond_2

    .line 51
    .line 52
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    .line 53
    .line 54
    .line 55
    move-result p2

    .line 56
    if-eqz p2, :cond_2

    .line 57
    .line 58
    iget-object p0, p0, Losh;->e:Ljava/lang/Object;

    .line 59
    .line 60
    move-object p2, p1

    .line 61
    check-cast p2, Likq;

    .line 62
    .line 63
    iget-object p2, p2, Likq;->a:Ljava/lang/String;

    .line 64
    .line 65
    check-cast p0, Lips;

    .line 66
    .line 67
    invoke-virtual {p0, p1}, Lips;->g(Lily;)Ljava/io/File;

    .line 68
    .line 69
    .line 70
    move-result-object p1

    .line 71
    sget-object p3, Lits;->g:Lits;

    .line 72
    .line 73
    iget-object p0, p0, Lips;->g:Lilg;

    .line 74
    .line 75
    invoke-virtual {p0, p2, p1, p3}, Lilg;->b(Ljava/lang/String;Ljava/io/File;Lits;)Z

    .line 76
    .line 77
    .line 78
    :cond_2
    return-void
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final i(Lino;Lily;Lily;)V
    .locals 7

    .line 1
    iget-object v0, p0, Losh;->e:Ljava/lang/Object;

    .line 2
    .line 3
    check-cast v0, Lips;

    .line 4
    .line 5
    invoke-virtual {v0, p3}, Lips;->f(Lily;)Ljava/io/File;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    invoke-virtual {v0, p2}, Lips;->f(Lily;)Ljava/io/File;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    invoke-virtual {p1}, Lino;->o()Lily;

    .line 14
    .line 15
    .line 16
    move-result-object v2

    .line 17
    invoke-virtual {p1}, Lino;->k()Ljava/lang/String;

    .line 18
    .line 19
    .line 20
    move-result-object v3

    .line 21
    invoke-static {v2, v3}, Liln;->a(Lily;Ljava/lang/String;)Lily;

    .line 22
    .line 23
    .line 24
    move-result-object v2

    .line 25
    invoke-virtual {p0, v2, p2, p1}, Losh;->h(Lily;Lily;Lino;)V

    .line 26
    .line 27
    .line 28
    sget-object v2, Lilj;->c:Llph;

    .line 29
    .line 30
    invoke-virtual {v2}, Llpf;->l()Lloq;

    .line 31
    .line 32
    .line 33
    move-result-object v2

    .line 34
    const-string v3, "FetchPipeline.java"

    .line 35
    .line 36
    const-string v4, "com/google/android/libraries/micore/superpacks/packs/FetchPipeline"

    .line 37
    .line 38
    const-string v5, "unstage"

    .line 39
    .line 40
    const/16 v6, 0x2ab

    .line 41
    .line 42
    invoke-interface {v2, v4, v5, v6, v3}, Llpe;->j(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;)Lloq;

    .line 43
    .line 44
    .line 45
    move-result-object v2

    .line 46
    check-cast v2, Llpe;

    .line 47
    .line 48
    invoke-virtual {p1}, Lino;->o()Lily;

    .line 49
    .line 50
    .line 51
    move-result-object v3

    .line 52
    invoke-static {v0}, Lina;->g(Ljava/io/File;)Ljava/lang/String;

    .line 53
    .line 54
    .line 55
    move-result-object v4

    .line 56
    invoke-static {v1}, Lina;->g(Ljava/io/File;)Ljava/lang/String;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    const-string v6, "Unstaging pack %s from staged file %s to final file %s"

    .line 61
    .line 62
    invoke-interface {v2, v6, v3, v4, v5}, Llpe;->K(Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 63
    .line 64
    .line 65
    sget-object v2, Lits;->h:Lits;

    .line 66
    .line 67
    iget-object v3, p0, Losh;->e:Ljava/lang/Object;

    .line 68
    .line 69
    check-cast v3, Lips;

    .line 70
    .line 71
    const/4 v4, 0x0

    .line 72
    invoke-virtual {v3, p3, v2, v4}, Lips;->r(Lily;Lits;Z)Z

    .line 73
    .line 74
    .line 75
    iget-object v2, p0, Losh;->e:Ljava/lang/Object;

    .line 76
    .line 77
    check-cast v2, Lips;

    .line 78
    .line 79
    invoke-virtual {v2, p2}, Lips;->i(Lily;)Ljava/lang/String;

    .line 80
    .line 81
    .line 82
    move-result-object p2

    .line 83
    invoke-virtual {v2, p3, p2}, Lips;->p(Lily;Ljava/lang/String;)V

    .line 84
    .line 85
    .line 86
    invoke-virtual {p1}, Lino;->e()Linc;

    .line 87
    .line 88
    .line 89
    move-result-object p1

    .line 90
    if-eqz p1, :cond_0

    .line 91
    .line 92
    iget-object p2, p0, Losh;->e:Ljava/lang/Object;

    .line 93
    .line 94
    check-cast p2, Lips;

    .line 95
    .line 96
    invoke-virtual {p2, p3, p1}, Lips;->q(Lily;Linc;)V

    .line 97
    .line 98
    .line 99
    :cond_0
    invoke-virtual {v0, v1}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    .line 100
    .line 101
    .line 102
    move-result p1

    .line 103
    if-eqz p1, :cond_1

    .line 104
    .line 105
    monitor-enter p0

    .line 106
    :try_start_0
    monitor-exit p0

    .line 107
    return-void

    .line 108
    :catchall_0
    move-exception p1

    .line 109
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 110
    throw p1

    .line 111
    :cond_1
    new-instance p0, Ljava/io/IOException;

    .line 112
    .line 113
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 114
    .line 115
    .line 116
    move-result-object p1

    .line 117
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 118
    .line 119
    .line 120
    move-result-object p2

    .line 121
    new-instance p3, Ljava/lang/StringBuilder;

    .line 122
    .line 123
    const-string v0, "Failed to rename staged file "

    .line 124
    .line 125
    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 126
    .line 127
    .line 128
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 129
    .line 130
    .line 131
    const-string p1, " to "

    .line 132
    .line 133
    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 134
    .line 135
    .line 136
    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 137
    .line 138
    .line 139
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 140
    .line 141
    .line 142
    move-result-object p1

    .line 143
    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw p0
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
    .line 222
    .line 223
    .line 224
    .line 225
    .line 226
    .line 227
    .line 228
    .line 229
    .line 230
    .line 231
    .line 232
    .line 233
    .line 234
    .line 235
    .line 236
    .line 237
    .line 238
    .line 239
    .line 240
    .line 241
    .line 242
    .line 243
    .line 244
    .line 245
    .line 246
    .line 247
    .line 248
    .line 249
    .line 250
    .line 251
    .line 252
    .line 253
    .line 254
    .line 255
    .line 256
    .line 257
    .line 258
    .line 259
    .line 260
    .line 261
    .line 262
    .line 263
    .line 264
    .line 265
    .line 266
    .line 267
    .line 268
    .line 269
    .line 270
    .line 271
    .line 272
    .line 273
    .line 274
    .line 275
    .line 276
    .line 277
    .line 278
    .line 279
    .line 280
    .line 281
    .line 282
    .line 283
    .line 284
    .line 285
    .line 286
    .line 287
    .line 288
    .line 289
    .line 290
    .line 291
    .line 292
    .line 293
    .line 294
    .line 295
    .line 296
    .line 297
    .line 298
    .line 299
    .line 300
    .line 301
    .line 302
    .line 303
    .line 304
    .line 305
    .line 306
    .line 307
    .line 308
    .line 309
    .line 310
    .line 311
    .line 312
    .line 313
    .line 314
    .line 315
    .line 316
    .line 317
    .line 318
    .line 319
    .line 320
    .line 321
    .line 322
    .line 323
    .line 324
    .line 325
    .line 326
    .line 327
    .line 328
    .line 329
    .line 330
    .line 331
    .line 332
    .line 333
    .line 334
    .line 335
    .line 336
    .line 337
    .line 338
    .line 339
    .line 340
    .line 341
    .line 342
    .line 343
    .line 344
    .line 345
    .line 346
    .line 347
    .line 348
    .line 349
    .line 350
    .line 351
    .line 352
    .line 353
    .line 354
    .line 355
    .line 356
    .line 357
    .line 358
    .line 359
    .line 360
    .line 361
    .line 362
    .line 363
    .line 364
    .line 365
    .line 366
    .line 367
    .line 368
    .line 369
    .line 370
    .line 371
    .line 372
    .line 373
    .line 374
    .line 375
    .line 376
    .line 377
    .line 378
    .line 379
    .line 380
    .line 381
    .line 382
    .line 383
    .line 384
    .line 385
    .line 386
    .line 387
    .line 388
    .line 389
    .line 390
    .line 391
    .line 392
    .line 393
    .line 394
    .line 395
    .line 396
    .line 397
    .line 398
    .line 399
    .line 400
    .line 401
    .line 402
    .line 403
    .line 404
    .line 405
    .line 406
    .line 407
    .line 408
    .line 409
    .line 410
    .line 411
    .line 412
    .line 413
    .line 414
    .line 415
    .line 416
    .line 417
    .line 418
    .line 419
    .line 420
    .line 421
    .line 422
    .line 423
    .line 424
    .line 425
    .line 426
    .line 427
    .line 428
    .line 429
    .line 430
    .line 431
    .line 432
    .line 433
    .line 434
    .line 435
    .line 436
    .line 437
    .line 438
    .line 439
    .line 440
    .line 441
    .line 442
    .line 443
    .line 444
    .line 445
    .line 446
    .line 447
    .line 448
    .line 449
    .line 450
    .line 451
    .line 452
    .line 453
    .line 454
    .line 455
    .line 456
    .line 457
    .line 458
    .line 459
    .line 460
    .line 461
    .line 462
    .line 463
    .line 464
    .line 465
    .line 466
    .line 467
    .line 468
    .line 469
    .line 470
    .line 471
    .line 472
    .line 473
    .line 474
    .line 475
    .line 476
    .line 477
    .line 478
    .line 479
    .line 480
    .line 481
    .line 482
    .line 483
    .line 484
    .line 485
    .line 486
    .line 487
    .line 488
    .line 489
    .line 490
    .line 491
    .line 492
    .line 493
    .line 494
    .line 495
    .line 496
    .line 497
    .line 498
    .line 499
    .line 500
.end method

.method public final j(Ljava/io/File;J)V
    .locals 4

    .line 1
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    const-string v1, "File "

    .line 6
    .line 7
    if-eqz v0, :cond_1

    .line 8
    .line 9
    iget-object p0, p0, Losh;->e:Ljava/lang/Object;

    .line 10
    .line 11
    check-cast p0, Lips;

    .line 12
    .line 13
    iget-object p0, p0, Lips;->g:Lilg;

    .line 14
    .line 15
    invoke-virtual {p0, p1}, Lilg;->a(Ljava/io/File;)J

    .line 16
    .line 17
    .line 18
    move-result-wide v2

    .line 19
    cmp-long p0, v2, p2

    .line 20
    .line 21
    if-nez p0, :cond_0

    .line 22
    .line 23
    return-void

    .line 24
    :cond_0
    new-instance p0, Lirw;

    .line 25
    .line 26
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    .line 27
    .line 28
    .line 29
    move-result-object p1

    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    .line 31
    .line 32
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 36
    .line 37
    .line 38
    const-string p1, " does not have the expected size: "

    .line 39
    .line 40
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 41
    .line 42
    .line 43
    invoke-virtual {v0, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 44
    .line 45
    .line 46
    const-string p1, ", actual: "

    .line 47
    .line 48
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 49
    .line 50
    .line 51
    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    .line 52
    .line 53
    .line 54
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-direct {p0, p1}, Lirw;-><init>(Ljava/lang/String;)V

    .line 59
    .line 60
    .line 61
    throw p0

    .line 62
    :cond_1
    new-instance p0, Lirw;

    .line 63
    .line 64
    const-string p2, " does not exist"

    .line 65
    .line 66
    invoke-static {p1, v1, p2}, Lbfn;->c(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    .line 67
    .line 68
    .line 69
    move-result-object p1

    .line 70
    invoke-direct {p0, p1}, Lirw;-><init>(Ljava/lang/String;)V

    .line 71
    .line 72
    .line 73
    throw p0
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
    .line 98
    .line 99
    .line 100
    .line 101
    .line 102
    .line 103
    .line 104
    .line 105
    .line 106
    .line 107
    .line 108
    .line 109
    .line 110
    .line 111
    .line 112
    .line 113
    .line 114
    .line 115
    .line 116
    .line 117
    .line 118
    .line 119
    .line 120
    .line 121
    .line 122
    .line 123
    .line 124
    .line 125
    .line 126
    .line 127
    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    .line 133
    .line 134
    .line 135
    .line 136
    .line 137
    .line 138
    .line 139
    .line 140
    .line 141
    .line 142
    .line 143
    .line 144
    .line 145
    .line 146
    .line 147
    .line 148
    .line 149
    .line 150
    .line 151
    .line 152
    .line 153
    .line 154
    .line 155
    .line 156
    .line 157
    .line 158
    .line 159
    .line 160
    .line 161
    .line 162
    .line 163
    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    .line 169
    .line 170
    .line 171
    .line 172
    .line 173
    .line 174
    .line 175
    .line 176
    .line 177
    .line 178
    .line 179
    .line 180
    .line 181
    .line 182
    .line 183
    .line 184
    .line 185
    .line 186
    .line 187
    .line 188
    .line 189
    .line 190
    .line 191
    .line 192
    .line 193
    .line 194
    .line 195
    .line 196
    .line 197
    .line 198
    .line 199
    .line 200
    .line 201
    .line 202
    .line 203
    .line 204
    .line 205
    .line 206
    .line 207
    .line 208
    .line 209
    .line 210
    .line 211
    .line 212
    .line 213
    .line 214
    .line 215
    .line 216
    .line 217
    .line 218
    .line 219
    .line 220
    .line 221
.end method

.method public final l(Ljava/util/EnumMap;Lchz;Ljava/util/Locale;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-virtual {p1, p2}, Ljava/util/EnumMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    check-cast p1, Ljava/lang/Integer;

    .line 6
    .line 7
    if-nez p1, :cond_0

    .line 8
    .line 9
    const-string p0, ""

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    iget-object p0, p0, Losh;->e:Ljava/lang/Object;

    .line 13
    .line 14
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    .line 15
    .line 16
    .line 17
    move-result p1

    .line 18
    check-cast p0, Landroid/content/Context;

    .line 19
    .line 20
    invoke-static {p0, p3, p1}, Lws;->t(Landroid/content/Context;Ljava/util/Locale;I)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p0

    .line 24
    return-object p0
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final m(Lchz;Ljava/util/Locale;Z)Ljava/lang/String;
    .locals 0

    .line 1
    if-eqz p3, :cond_0

    .line 2
    .line 3
    iget-object p3, p0, Losh;->b:Ljava/lang/Object;

    .line 4
    .line 5
    check-cast p3, Ljava/util/EnumMap;

    .line 6
    .line 7
    invoke-virtual {p0, p3, p1, p2}, Losh;->l(Ljava/util/EnumMap;Lchz;Ljava/util/Locale;)Ljava/lang/String;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    goto :goto_0

    .line 12
    :cond_0
    iget-object p3, p0, Losh;->c:Ljava/lang/Object;

    .line 13
    .line 14
    check-cast p3, Ljava/util/EnumMap;

    .line 15
    .line 16
    invoke-virtual {p0, p3, p1, p2}, Losh;->l(Ljava/util/EnumMap;Lchz;Ljava/util/Locale;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    :goto_0
    return-object p0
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
    .line 70
    .line 71
    .line 72
    .line 73
    .line 74
    .line 75
    .line 76
    .line 77
    .line 78
    .line 79
    .line 80
    .line 81
    .line 82
    .line 83
    .line 84
    .line 85
    .line 86
    .line 87
    .line 88
    .line 89
    .line 90
    .line 91
    .line 92
    .line 93
    .line 94
    .line 95
    .line 96
    .line 97
.end method

.method public final n(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "key"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Losh;->b:Ljava/lang/Object;

    .line 7
    .line 8
    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Losh;->e:Ljava/lang/Object;

    .line 12
    .line 13
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object v0

    .line 17
    check-cast v0, Lope;

    .line 18
    .line 19
    if-eqz v0, :cond_0

    .line 20
    .line 21
    invoke-virtual {v0, p2}, Lope;->d(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    :cond_0
    iget-object p0, p0, Losh;->a:Ljava/lang/Object;

    .line 25
    .line 26
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    check-cast p0, Lope;

    .line 31
    .line 32
    if-nez p0, :cond_1

    .line 33
    .line 34
    return-void

    .line 35
    :cond_1
    invoke-virtual {p0, p2}, Lope;->d(Ljava/lang/Object;)V

    .line 36
    .line 37
    .line 38
    return-void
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
