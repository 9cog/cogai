.class Lb2/l$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb2/l;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# static fields
.field static final a:Lb2/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Landroidx/webkit/internal/x0;

    invoke-direct {v0}, Landroidx/webkit/internal/x0;-><init>()V

    sput-object v0, Lb2/l$a;->a:Lb2/l;

    return-void
.end method
