.class public final synthetic Ln6/g;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/s$c;


# instance fields
.field public final synthetic a:Ln6/t;

.field public final synthetic b:Ljava/util/concurrent/Executor;


# direct methods
.method public synthetic constructor <init>(Ln6/t;Ljava/util/concurrent/Executor;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ln6/g;->a:Ln6/t;

    iput-object p2, p0, Ln6/g;->b:Ljava/util/concurrent/Executor;

    return-void
.end method


# virtual methods
.method public final a(Lx/l1;)V
    .locals 2

    iget-object v0, p0, Ln6/g;->a:Ln6/t;

    iget-object v1, p0, Ln6/g;->b:Ljava/util/concurrent/Executor;

    invoke-static {v0, v1, p1}, Ln6/t;->e(Ln6/t;Ljava/util/concurrent/Executor;Lx/l1;)V

    return-void
.end method
