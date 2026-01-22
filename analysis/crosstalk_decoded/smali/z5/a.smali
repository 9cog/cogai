.class public interface abstract Lz5/a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;
.implements Landroidx/lifecycle/k;
.implements Lz2/g;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/io/Closeable;",
        "Landroidx/lifecycle/k;",
        "Lz2/g;"
    }
.end annotation


# virtual methods
.method public abstract close()V
    .annotation runtime Landroidx/lifecycle/t;
        value = .enum Landroidx/lifecycle/g$a;->ON_DESTROY:Landroidx/lifecycle/g$a;
    .end annotation
.end method

.method public abstract o(Le6/a;)Lw3/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Le6/a;",
            ")",
            "Lw3/l<",
            "Ljava/util/List<",
            "Lb6/a;",
            ">;>;"
        }
    .end annotation
.end method
