.class final Lr3/rc;
.super Lr3/mc;
.source "SourceFile"


# static fields
.field static final i:Lr3/mc;


# instance fields
.field final transient g:[Ljava/lang/Object;

.field private final transient h:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lr3/rc;

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    invoke-direct {v0, v2, v1}, Lr3/rc;-><init>([Ljava/lang/Object;I)V

    sput-object v0, Lr3/rc;->i:Lr3/mc;

    return-void
.end method

.method constructor <init>([Ljava/lang/Object;I)V
    .locals 0

    invoke-direct {p0}, Lr3/mc;-><init>()V

    iput-object p1, p0, Lr3/rc;->g:[Ljava/lang/Object;

    iput p2, p0, Lr3/rc;->h:I

    return-void
.end method


# virtual methods
.method final g([Ljava/lang/Object;I)I
    .locals 2

    iget-object p2, p0, Lr3/rc;->g:[Ljava/lang/Object;

    iget v0, p0, Lr3/rc;->h:I

    const/4 v1, 0x0

    invoke-static {p2, v1, p1, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget p1, p0, Lr3/rc;->h:I

    return p1
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lr3/rc;->h:I

    const-string v1, "index"

    invoke-static {p1, v0, v1}, Lr3/f4;->a(IILjava/lang/String;)I

    iget-object v0, p0, Lr3/rc;->g:[Ljava/lang/Object;

    aget-object p1, v0, p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p1
.end method

.method final m()I
    .locals 1

    iget v0, p0, Lr3/rc;->h:I

    return v0
.end method

.method final o()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method final s()[Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lr3/rc;->g:[Ljava/lang/Object;

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lr3/rc;->h:I

    return v0
.end method
