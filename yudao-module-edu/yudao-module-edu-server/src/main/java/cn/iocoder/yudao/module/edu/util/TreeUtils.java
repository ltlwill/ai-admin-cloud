package cn.iocoder.yudao.module.edu.util;

import cn.iocoder.yudao.module.edu.dal.dataobject.resourcecategory.ResourceCategoryDO;

import java.util.*;
import java.util.stream.Collectors;

/**
 * 树形结构工具类
 */
public class TreeUtils {

    /**
     * 将ResourceCategoryDO列表转换为树形结构
     *
     * @param categories 分类列表
     * @return 树形结构列表
     */
    public static List<ResourceCategoryTreeNode> buildResourceCategoryTree(List<ResourceCategoryDO> categories) {
        if (categories == null || categories.isEmpty()) {
            return new ArrayList<>();
        }

        // 转换为TreeNode列表
        List<ResourceCategoryTreeNode> nodes = categories.stream()
                .map(ResourceCategoryTreeNode::new)
                .collect(Collectors.toList());

        // 构建父子关系映射
        Map<Long, ResourceCategoryTreeNode> nodeMap = nodes.stream()
                .collect(Collectors.toMap(ResourceCategoryTreeNode::getId, node -> node));

        // 构建树形结构
        List<ResourceCategoryTreeNode> rootNodes = new ArrayList<>();
        for (ResourceCategoryTreeNode node : nodes) {
            Long parentId = node.getParentId();
            if (parentId == null || parentId == 0) {
                // 根节点
                rootNodes.add(node);
            } else {
                // 子节点
                ResourceCategoryTreeNode parent = nodeMap.get(parentId);
                if (parent != null) {
                    parent.addChild(node);
                }
            }
        }
        rootNodes.sort((o1, o2) -> o1.getWeight().compareTo(o2.getWeight()));
        return rootNodes;
    }

    /**
     * ResourceCategory树节点
     */
    public static class ResourceCategoryTreeNode {
        private Long id;
        private Long parentId;
        private String name;
        private String label;
        private Integer type;
        private Integer weight;
        private Integer status;
        private String remark;
        private List<ResourceCategoryTreeNode> children;

        public ResourceCategoryTreeNode() {
            this.children = new ArrayList<>();
        }

        public ResourceCategoryTreeNode(ResourceCategoryDO category) {
            this.id = category.getId();
            this.parentId = category.getParentId();
            this.name = category.getName();
            this.label = category.getName();
            this.type = category.getType();
            this.weight = category.getWeight();
            this.status = category.getStatus();
            this.remark = category.getRemark();
            this.children = new ArrayList<>();
        }

        public void addChild(ResourceCategoryTreeNode child) {
            if (this.children == null) {
                this.children = new ArrayList<>();
            }
            this.children.add(child);
            this.children.sort((o1,     o2) -> o1.getWeight().compareTo(o2.getWeight()));
        }

        // Getters and Setters
        public Long getId() {
            return id;
        }

        public void setId(Long id) {
            this.id = id;
        }

        public Long getParentId() {
            return parentId;
        }

        public void setParentId(Long parentId) {
            this.parentId = parentId;
        }

        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
            this.label = name;
        }

        public String getLabel() {
            return label;
        }

        public void setLabel(String label) {
            this.label = label;
        }

        public Integer getType() {
            return type;
        }

        public void setType(Integer type) {
            this.type = type;
        }

        public Integer getWeight() {
            return weight;
        }

        public void setWeight(Integer weight) {
            this.weight = weight;
        }

        public Integer getStatus() {
            return status;
        }

        public void setStatus(Integer status) {
            this.status = status;
        }

        public String getRemark() {
            return remark;
        }

        public void setRemark(String remark) {
            this.remark = remark;
        }

        public List<ResourceCategoryTreeNode> getChildren() {
            return children;
        }

        public void setChildren(List<ResourceCategoryTreeNode> children) {
            this.children = children;
        }
    }
}
