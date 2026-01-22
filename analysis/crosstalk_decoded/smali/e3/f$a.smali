.class public Le3/f$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le3/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "a"
.end annotation


# instance fields
.field private final a:Ljava/util/List;

.field private b:Le3/a;

.field private c:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Le3/f$a;->a:Ljava/util/List;

    return-void
.end method


# virtual methods
.method public a(Lz2/g;)Le3/f$a;
    .locals 1

    iget-object v0, p0, Le3/f$a;->a:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public b()Le3/f;
    .locals 7

    new-instance v6, Le3/f;

    iget-object v1, p0, Le3/f$a;->a:Ljava/util/List;

    iget-object v2, p0, Le3/f$a;->b:Le3/a;

    iget-object v3, p0, Le3/f$a;->c:Ljava/util/concurrent/Executor;

    const/4 v4, 0x1

    const/4 v5, 0x0

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, Le3/f;-><init>(Ljava/util/List;Le3/a;Ljava/util/concurrent/Executor;ZLe3/k;)V

    return-object v6
.end method
