.class final Lp3/t;
.super Lp3/n;
.source "SourceFile"


# static fields
.field static final j:Lp3/n;


# instance fields
.field final transient h:[Ljava/lang/Object;

.field private final transient i:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lp3/t;

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    invoke-direct {v0, v2, v1}, Lp3/t;-><init>([Ljava/lang/Object;I)V

    sput-object v0, Lp3/t;->j:Lp3/n;

    return-void
.end method

.method constructor <init>([Ljava/lang/Object;I)V
    .locals 0

    invoke-direct {p0}, Lp3/n;-><init>()V

    iput-object p1, p0, Lp3/t;->h:[Ljava/lang/Object;

    iput p2, p0, Lp3/t;->i:I

    return-void
.end method


# virtual methods
.method final g([Ljava/lang/Object;I)I
    .locals 2

    iget-object p2, p0, Lp3/t;->h:[Ljava/lang/Object;

    iget v0, p0, Lp3/t;->i:I

    const/4 v1, 0x0

    invoke-static {p2, v1, p1, v1, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget p1, p0, Lp3/t;->i:I

    return p1
.end method

.method public final get(I)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lp3/t;->i:I

    const-string v1, "index"

    invoke-static {p1, v0, v1}, Lp3/d;->a(IILjava/lang/String;)I

    iget-object v0, p0, Lp3/t;->h:[Ljava/lang/Object;

    aget-object p1, v0, p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object p1
.end method

.method final m()I
    .locals 1

    iget v0, p0, Lp3/t;->i:I

    return v0
.end method

.method final o()I
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method final s()[Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lp3/t;->h:[Ljava/lang/Object;

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lp3/t;->i:I

    return v0
.end method
