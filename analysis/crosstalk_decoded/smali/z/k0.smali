.class public final synthetic Lz/k0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw0/a;


# instance fields
.field public final synthetic a:Lz/m0;


# direct methods
.method public synthetic constructor <init>(Lz/m0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz/k0;->a:Lz/m0;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lz/k0;->a:Lz/m0;

    check-cast p1, Landroidx/camera/core/o;

    invoke-static {v0, p1}, Lz/m0;->b(Lz/m0;Landroidx/camera/core/o;)V

    return-void
.end method
