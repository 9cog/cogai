.class public final Lfea;
.super Ljava/lang/Object;
.source "PG"

# interfaces
.implements Lfdc;


# instance fields
.field public final a:Z

.field private final b:Lofi;


# direct methods
.method public synthetic constructor <init>(Lofi;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-direct {p0, p1, v0}, Lfea;-><init>(Lofi;Z)V

    return-void
.end method

.method public constructor <init>(Lofi;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lfea;->b:Lofi;

    iput-boolean p2, p0, Lfea;->a:Z

    return-void
.end method


# virtual methods
.method public final e(Lewx;)Lewx;
    .locals 2

    .line 1
    const-string v0, "predictionUpdate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Logo;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lfea;->b:Lofi;

    .line 7
    .line 8
    invoke-interface {v0}, Lofi;->a()Ljava/lang/Object;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    check-cast v0, Ljava/util/Set;

    .line 13
    .line 14
    new-instance v1, Lfdz;

    .line 15
    .line 16
    invoke-direct {v1, p0, v0}, Lfdz;-><init>(Lfea;Ljava/util/Set;)V

    .line 17
    .line 18
    .line 19
    iget-object p0, p1, Lewx;->b:Ljava/util/List;

    .line 20
    .line 21
    invoke-static {p0, v1}, Lobr;->aH(Ljava/util/List;Loft;)V

    .line 22
    .line 23
    .line 24
    return-object p1
    .line 25
.end method
