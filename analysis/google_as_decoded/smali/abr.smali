.class public final Labr;
.super Labl;
.source "PG"


# instance fields
.field private final j:Ljava/lang/String;

.field private final k:Labs;


# direct methods
.method public constructor <init>(Labs;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Labl;-><init>()V

    iput-object p2, p0, Labr;->j:Ljava/lang/String;

    iput-object p1, p0, Labr;->k:Labs;

    return-void
.end method

.method public constructor <init>(Labs;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 2
    invoke-direct {p0, p3}, Labl;-><init>(Ljava/lang/Object;)V

    iput-object p2, p0, Labr;->j:Ljava/lang/String;

    iput-object p1, p0, Labr;->k:Labs;

    return-void
.end method


# virtual methods
.method public final h(Ljava/lang/Object;)V
    .locals 2

    .line 1
    iget-object v0, p0, Labr;->k:Labs;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    iget-object v1, p0, Labr;->j:Ljava/lang/String;

    .line 6
    .line 7
    iget-object v0, v0, Labs;->b:Ljava/lang/Object;

    .line 8
    .line 9
    check-cast v0, Losh;

    .line 10
    .line 11
    invoke-virtual {v0, v1, p1}, Losh;->n(Ljava/lang/String;Ljava/lang/Object;)V

    .line 12
    .line 13
    .line 14
    :cond_0
    invoke-super {p0, p1}, Labl;->h(Ljava/lang/Object;)V

    .line 15
    .line 16
    .line 17
    return-void
    .line 18
    .line 19
    .line 20
    .line 21
    .line 22
    .line 23
    .line 24
    .line 25
.end method
