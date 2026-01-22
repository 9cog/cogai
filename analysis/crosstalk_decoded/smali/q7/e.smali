.class public interface abstract Lq7/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lq7/g$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lq7/e$a;,
        Lq7/e$b;
    }
.end annotation


# static fields
.field public static final d:Lq7/e$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lq7/e$b;->e:Lq7/e$b;

    sput-object v0, Lq7/e;->d:Lq7/e$b;

    return-void
.end method


# virtual methods
.method public abstract G(Lq7/d;)Lq7/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lq7/d<",
            "-TT;>;)",
            "Lq7/d<",
            "TT;>;"
        }
    .end annotation
.end method

.method public abstract r(Lq7/d;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lq7/d<",
            "*>;)V"
        }
    .end annotation
.end method
