.class final Lq3/g1;
.super Lq3/l0;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# instance fields
.field final e:Ljava/lang/Object;

.field final f:Ljava/lang/Object;


# direct methods
.method constructor <init>(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    invoke-direct {p0}, Lq3/l0;-><init>()V

    iput-object p1, p0, Lq3/g1;->e:Ljava/lang/Object;

    iput-object p2, p0, Lq3/g1;->f:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final getKey()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lq3/g1;->e:Ljava/lang/Object;

    return-object v0
.end method

.method public final getValue()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lq3/g1;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final setValue(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    new-instance p1, Ljava/lang/UnsupportedOperationException;

    invoke-direct {p1}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw p1
.end method
