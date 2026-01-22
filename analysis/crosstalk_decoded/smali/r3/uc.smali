.class final Lr3/uc;
.super Lr3/pc;
.source "SourceFile"


# instance fields
.field private final transient g:Lr3/oc;

.field private final transient h:Lr3/mc;


# direct methods
.method constructor <init>(Lr3/oc;Lr3/mc;)V
    .locals 0

    invoke-direct {p0}, Lr3/pc;-><init>()V

    iput-object p1, p0, Lr3/uc;->g:Lr3/oc;

    iput-object p2, p0, Lr3/uc;->h:Lr3/mc;

    return-void
.end method


# virtual methods
.method public final contains(Ljava/lang/Object;)Z
    .locals 1

    iget-object v0, p0, Lr3/uc;->g:Lr3/oc;

    invoke-virtual {v0, p1}, Lr3/oc;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method final g([Ljava/lang/Object;I)I
    .locals 1

    iget-object p2, p0, Lr3/uc;->h:Lr3/mc;

    const/4 v0, 0x0

    invoke-virtual {p2, p1, v0}, Lr3/la;->g([Ljava/lang/Object;I)I

    move-result p1

    return p1
.end method

.method public final synthetic iterator()Ljava/util/Iterator;
    .locals 2

    iget-object v0, p0, Lr3/uc;->h:Lr3/mc;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lr3/mc;->y(I)Lr3/d;

    move-result-object v0

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget-object v0, p0, Lr3/uc;->g:Lr3/oc;

    invoke-interface {v0}, Ljava/util/Map;->size()I

    move-result v0

    return v0
.end method
