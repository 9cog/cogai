.class public final synthetic Lf2/i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lw3/g;


# instance fields
.field public final synthetic a:Lf2/j;

.field public final synthetic b:Landroid/app/Activity;

.field public final synthetic c:Le2/a;


# direct methods
.method public synthetic constructor <init>(Lf2/j;Landroid/app/Activity;Le2/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lf2/i;->a:Lf2/j;

    iput-object p2, p0, Lf2/i;->b:Landroid/app/Activity;

    iput-object p3, p0, Lf2/i;->c:Le2/a;

    return-void
.end method


# virtual methods
.method public final d(Ljava/lang/Exception;)V
    .locals 3

    iget-object v0, p0, Lf2/i;->a:Lf2/j;

    iget-object v1, p0, Lf2/i;->b:Landroid/app/Activity;

    iget-object v2, p0, Lf2/i;->c:Le2/a;

    invoke-static {v0, v1, v2, p1}, Lf2/j;->g(Lf2/j;Landroid/app/Activity;Le2/a;Ljava/lang/Exception;)V

    return-void
.end method
