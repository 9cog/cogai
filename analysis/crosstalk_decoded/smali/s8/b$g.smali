.class Ls8/b$g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly8/d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ls8/b;->T(Lf7/j;Lf7/k$d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lf7/k$d;

.field final synthetic b:Ls8/b;


# direct methods
.method constructor <init>(Ls8/b;Lf7/k$d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    iput-object p1, p0, Ls8/b$g;->b:Ls8/b;

    iput-object p2, p0, Ls8/b$g;->a:Lf7/k$d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    iget-object v0, p0, Ls8/b$g;->a:Lf7/k$d;

    invoke-interface {v0, p1}, Lf7/k$d;->success(Ljava/lang/Object;)V

    return-void
.end method
