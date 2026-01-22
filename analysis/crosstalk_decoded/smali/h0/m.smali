.class public final synthetic Lh0/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic e:Lx/l1;


# direct methods
.method public synthetic constructor <init>(Lx/l1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lh0/m;->e:Lx/l1;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Lh0/m;->e:Lx/l1;

    invoke-virtual {v0}, Lx/l1;->y()Z

    return-void
.end method
