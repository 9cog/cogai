.class public Lf3/a;
.super Lc3/a;
.source "SourceFile"


# static fields
.field public static final CREATOR:Landroid/os/Parcelable$Creator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/Parcelable$Creator<",
            "Lf3/a;",
            ">;"
        }
    .end annotation
.end field

.field private static final i:Ljava/util/Comparator;


# instance fields
.field private final e:Ljava/util/List;

.field private final f:Z

.field private final g:Ljava/lang/String;

.field private final h:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lf3/f;

    invoke-direct {v0}, Lf3/f;-><init>()V

    sput-object v0, Lf3/a;->CREATOR:Landroid/os/Parcelable$Creator;

    sget-object v0, Lf3/e;->a:Lf3/e;

    sput-object v0, Lf3/a;->i:Ljava/util/Comparator;

    return-void
.end method

.method public constructor <init>(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Lc3/a;-><init>()V

    invoke-static {p1}, Lb3/r;->k(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, p0, Lf3/a;->e:Ljava/util/List;

    iput-boolean p2, p0, Lf3/a;->f:Z

    iput-object p3, p0, Lf3/a;->g:Ljava/lang/String;

    iput-object p4, p0, Lf3/a;->h:Ljava/lang/String;

    return-void
.end method

.method public static b(Le3/f;)Lf3/a;
    .locals 1

    invoke-virtual {p0}, Le3/f;->a()Ljava/util/List;

    move-result-object p0

    const/4 v0, 0x1

    invoke-static {p0, v0}, Lf3/a;->d(Ljava/util/List;Z)Lf3/a;

    move-result-object p0

    return-object p0
.end method

.method static d(Ljava/util/List;Z)Lf3/a;
    .locals 2

    new-instance v0, Ljava/util/TreeSet;

    sget-object v1, Lf3/a;->i:Ljava/util/Comparator;

    invoke-direct {v0, v1}, Ljava/util/TreeSet;-><init>(Ljava/util/Comparator;)V

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lz2/g;

    invoke-interface {v1}, Lz2/g;->a()[Ly2/c;

    move-result-object v1

    invoke-static {v0, v1}, Ljava/util/Collections;->addAll(Ljava/util/Collection;[Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance p0, Lf3/a;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const/4 v0, 0x0

    invoke-direct {p0, v1, p1, v0, v0}, Lf3/a;-><init>(Ljava/util/List;ZLjava/lang/String;Ljava/lang/String;)V

    return-object p0
.end method


# virtual methods
.method public c()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ly2/c;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lf3/a;->e:Ljava/util/List;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lf3/a;

    if-nez v1, :cond_1

    return v0

    :cond_1
    check-cast p1, Lf3/a;

    iget-boolean v1, p0, Lf3/a;->f:Z

    iget-boolean v2, p1, Lf3/a;->f:Z

    if-ne v1, v2, :cond_2

    iget-object v1, p0, Lf3/a;->e:Ljava/util/List;

    iget-object v2, p1, Lf3/a;->e:Ljava/util/List;

    invoke-static {v1, v2}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lf3/a;->g:Ljava/lang/String;

    iget-object v2, p1, Lf3/a;->g:Ljava/lang/String;

    invoke-static {v1, v2}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lf3/a;->h:Ljava/lang/String;

    iget-object p1, p1, Lf3/a;->h:Ljava/lang/String;

    invoke-static {v1, p1}, Lb3/q;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    return v0
.end method

.method public final hashCode()I
    .locals 3

    const/4 v0, 0x4

    new-array v0, v0, [Ljava/lang/Object;

    iget-boolean v1, p0, Lf3/a;->f:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    iget-object v1, p0, Lf3/a;->e:Ljava/util/List;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    iget-object v1, p0, Lf3/a;->g:Ljava/lang/String;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    iget-object v1, p0, Lf3/a;->h:Ljava/lang/String;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    invoke-static {v0}, Lb3/q;->b([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public final writeToParcel(Landroid/os/Parcel;I)V
    .locals 3

    invoke-static {p1}, Lc3/c;->a(Landroid/os/Parcel;)I

    move-result p2

    invoke-virtual {p0}, Lf3/a;->c()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-static {p1, v1, v0, v2}, Lc3/c;->r(Landroid/os/Parcel;ILjava/util/List;Z)V

    iget-boolean v0, p0, Lf3/a;->f:Z

    const/4 v1, 0x2

    invoke-static {p1, v1, v0}, Lc3/c;->c(Landroid/os/Parcel;IZ)V

    iget-object v0, p0, Lf3/a;->g:Ljava/lang/String;

    const/4 v1, 0x3

    invoke-static {p1, v1, v0, v2}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    iget-object v0, p0, Lf3/a;->h:Ljava/lang/String;

    const/4 v1, 0x4

    invoke-static {p1, v1, v0, v2}, Lc3/c;->n(Landroid/os/Parcel;ILjava/lang/String;Z)V

    invoke-static {p1, p2}, Lc3/c;->b(Landroid/os/Parcel;I)V

    return-void
.end method
