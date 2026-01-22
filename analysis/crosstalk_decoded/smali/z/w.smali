.class public final synthetic Lz/w;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/camera/core/impl/o1$a;


# instance fields
.field public final synthetic a:Lz/x;

.field public final synthetic b:Landroidx/camera/core/impl/o1$a;


# direct methods
.method public synthetic constructor <init>(Lz/x;Landroidx/camera/core/impl/o1$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lz/w;->a:Lz/x;

    iput-object p2, p0, Lz/w;->b:Landroidx/camera/core/impl/o1$a;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/camera/core/impl/o1;)V
    .locals 2

    iget-object v0, p0, Lz/w;->a:Lz/x;

    iget-object v1, p0, Lz/w;->b:Landroidx/camera/core/impl/o1$a;

    invoke-static {v0, v1, p1}, Lz/x;->a(Lz/x;Landroidx/camera/core/impl/o1$a;Landroidx/camera/core/impl/o1;)V

    return-void
.end method
