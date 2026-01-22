.class Lb2/e$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# static fields
.field static final a:Lb2/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/webkit/internal/q0;

    invoke-direct {v0}, Landroidx/webkit/internal/q0;-><init>()V

    sput-object v0, Lb2/e$a;->a:Lb2/e;

    return-void
.end method
